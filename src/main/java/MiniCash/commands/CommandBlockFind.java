package MiniCash.commands;

import MiniCash.CommandBlockManager;
import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.block.CommandBlock;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CommandBlockFind implements BasicCommand {

    private long lastTime = 0;

    private static final long CD = 20_000;

    @Override
    public void execute(CommandSourceStack source, String[] args) {

        if (source.getExecutor() instanceof Player player){

            long currentTime = System.currentTimeMillis();
            long time = currentTime - lastTime;

            if (time < CD) {

                player.sendMessage(CommandBlockManager.getMessage(
                        Component.text(
                                "このコマンドはラグを防ぐためのクールダウン中です"))
                        .color(NamedTextColor.RED)
                );

                return;
            }

            lastTime = currentTime;

            player.sendMessage(
                    CommandBlockManager.getMessage(
                            Component.text("コマンドブロック調査中・・・\nこの処理には時間がかかる可能性があります")
                    )
            );



            Chunk[] loadedChunks = player.getWorld().getLoadedChunks();

            List<String> results = new ArrayList<>();

            for (Chunk chunk : loadedChunks) {

                for (BlockState state : chunk.getTileEntities()) {

                    if (state instanceof CommandBlock commandBlock) {


                        Location loc = commandBlock.getLocation();
                        String cmd = commandBlock.getCommand();

                        results.add(String.format("§e- (%d, %d, %d) [%s]: /%s",
                                loc.getBlockX(), loc.getBlockY(), loc.getBlockZ(),
                                commandBlock.getType().name(),
                                cmd.isEmpty() ? "空" : cmd));

                    }
                }

            }


            player.sendMessage(
                    CommandBlockManager.getMessage(Component.text("調査が完了しました！ 発見数：" + results.size()))
            );

            for (String msg : results) {
                player.sendMessage(CommandBlockManager.getMessage(Component.text(msg)));
            }



        }else {
            source.getSender().sendMessage(Component.text("このコマンドはプレイヤーのみ実行可能です").color(NamedTextColor.RED));
        }

    }

    @Override
    public Collection<String> suggest(CommandSourceStack commandSourceStack, String[] args) {
        return BasicCommand.super.suggest(commandSourceStack, args);
    }

    @Override
    public boolean canUse(CommandSender sender) {
        return BasicCommand.super.canUse(sender);
    }

    @Override
    public @Nullable String permission() {
        return "commandblockmanager.admin";
    }
}
