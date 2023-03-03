package me.despical.survival;

import me.despical.commandframework.Command;
import me.despical.commandframework.CommandArguments;
import me.despical.commandframework.CommandFramework;
import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Player;

/**
 * @author Despical
 * <p>
 * Created at 1.02.2023
 */
public class Commands {

	public Commands(Main plugin) {
		CommandFramework commandFramework = new CommandFramework(plugin);
		commandFramework.registerCommands(this);
	}

	@Command(
			name = "target",
			senderType = Command.SenderType.PLAYER
	)
	public void setCompassCommand(CommandArguments arguments) {
		final Player player = arguments.getSender();

		if (arguments.isArgumentsEmpty()) {
			player.setCompassTarget(player.getLocation());
			player.sendMessage("Compass location set as your current location.");
			return;
		}

		final String targetName = arguments.getArgument(0);
		final Player target = Bukkit.getServer().getPlayer(targetName);

		if (target == null) {
			player.sendMessage("Target (" + targetName + ") is not online!");
			return;
		}

		player.setCompassTarget(target.getLocation());
	}

	@Command(
			name = "test"
	)
	public void testCommand(CommandArguments arguments) {
		final Player player = arguments.getSender();

		Pig pig = (Pig) player.getWorld().spawnEntity(player.getLocation(), EntityType.PIG);
		pig.setCustomNameVisible(true);
		pig.setCustomName("Berke'nin domuzu");
	}
}