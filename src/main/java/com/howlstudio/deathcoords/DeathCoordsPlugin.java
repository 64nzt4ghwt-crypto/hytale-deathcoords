package com.howlstudio.deathcoords;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
/** DeathCoords — Remember and display last death location. /deathcoords to find your stuff. */
public final class DeathCoordsPlugin extends JavaPlugin {
    public DeathCoordsPlugin(JavaPluginInit init){super(init);}
    @Override protected void setup(){
        System.out.println("[DeathCoords] Loading...");
        DeathCoordsManager mgr=new DeathCoordsManager();
        CommandManager.get().register(mgr.getDeathCoordsCommand());
        CommandManager.get().register(mgr.getClearDeathCommand());
        System.out.println("[DeathCoords] Ready.");
    }
    @Override protected void shutdown(){System.out.println("[DeathCoords] Stopped.");}
}
