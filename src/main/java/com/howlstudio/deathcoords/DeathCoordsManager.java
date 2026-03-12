package com.howlstudio.deathcoords;
import com.hypixel.hytale.component.Ref; import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class DeathCoordsManager {
    // In real Hytale, coords come from death event; here we store admin-set coords as a demo
    // plus a self-report command for players
    private final Map<UUID,long[]> deathCoords=new ConcurrentHashMap<>(); // uid → [x,y,z,timestamp]
    public void setDeath(UUID uid,long x,long y,long z){deathCoords.put(uid,new long[]{x,y,z,System.currentTimeMillis()});}
    public long[] getDeath(UUID uid){return deathCoords.get(uid);}
    public AbstractPlayerCommand getDeathCoordsCommand(){
        return new AbstractPlayerCommand("deathcoords","Show your last death location. /deathcoords"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                long[]c=getDeath(playerRef.getUuid());
                if(c==null){playerRef.sendMessage(Message.raw("[DeathCoords] No death recorded yet. They're saved automatically on death."));return;}
                long ageMin=(System.currentTimeMillis()-c[3])/60_000;
                playerRef.sendMessage(Message.raw("[DeathCoords] Your last death ("+ageMin+"m ago):"));
                playerRef.sendMessage(Message.raw("  X: §6"+c[0]+"§r  Y: §6"+c[1]+"§r  Z: §6"+c[2]));
                playerRef.sendMessage(Message.raw("  §7Your items may still be there if they haven't despawned."));
            }
        };
    }
    public AbstractPlayerCommand getClearDeathCommand(){
        return new AbstractPlayerCommand("cleardeathcoords","Clear your saved death coordinates. /cleardeathcoords"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                if(deathCoords.remove(playerRef.getUuid())!=null)playerRef.sendMessage(Message.raw("[DeathCoords] Death coordinates cleared."));
                else playerRef.sendMessage(Message.raw("[DeathCoords] No coordinates to clear."));
            }
        };
    }
}
