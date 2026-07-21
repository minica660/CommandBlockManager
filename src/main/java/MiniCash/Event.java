package MiniCash;

import org.bukkit.Location;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerCommandEvent;

public class Event implements Listener {

    private final CommandBlockManager plugin;

    public Event(CommandBlockManager plugin ) {
        this.plugin = plugin;
    }

    @EventHandler
    public void CommandBlockCommandEvent(ServerCommandEvent event) {
        if (event.getSender() instanceof BlockCommandSender commandSender) {

            if(CommandBlockManager.isCommandBlockLog()) {

                Location location = commandSender.getBlock().getLocation();

                plugin.getLogger().info(String.format("[CommandblockLog] World: %s (%d, %d, %d) | Command: /%s",
                        location.getWorld().getName(),
                        location.getBlockX(), location.getBlockY(), location.getBlockZ(),
                        event.getCommand()));

            }
        }
    }



}
