package MiniCash;

import MiniCash.commands.CommandBlockFind;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class CommandBlockManager extends JavaPlugin {

    private static boolean commandBlockLog;

    public static boolean isCommandBlockLog() {
        return commandBlockLog;
    }



    @Override
    public void onEnable() {
        // Plugin startup logic
        getServer().getPluginManager().registerEvents(new Event(this), this);
        registerCommand("cmdm","自信のいるワールド内のコマンドブロックの場所を調べるよ！", List.of("commandblockfind"),new CommandBlockFind());

        getLogger().info("プラグイン起動完了！");

        saveDefaultConfig();

        commandBlockLog = getConfig().getBoolean("commandblockExecute", true);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }


    public static Component getMessage(Component message){

        return Component.text("[").color(NamedTextColor.GRAY).append(
                Component.text("CBManager").color(NamedTextColor.DARK_PURPLE)
                        .append(Component.text("]").color(NamedTextColor.GRAY))
                        .append(message)
        );

    }

}
