package me.despical.survival.scoreboard;

import me.despical.commons.scoreboard.ScoreboardLib;
import me.despical.commons.scoreboard.common.EntryBuilder;
import me.despical.commons.scoreboard.common.animation.HighlightedString;
import me.despical.commons.scoreboard.type.Entry;
import me.despical.commons.scoreboard.type.Scoreboard;
import me.despical.commons.scoreboard.type.ScoreboardHandler;
import me.despical.commons.util.Strings;
import me.despical.survival.Main;
import me.despical.survival.utils.Utils;
import org.apache.commons.lang3.StringUtils;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.*;

/**
 * @author Despical
 * <p>
 * Created at 31.01.2023
 */
public record ScoreboardManager(Main plugin) {

	private static final Set<Scoreboard> scoreboards = new HashSet<>();

	public ScoreboardManager {
		ScoreboardLib.setPluginInstance(plugin);

		plugin.getServer().getOnlinePlayers().forEach(this::createScoreboard);
	}

	public void createScoreboard(Player player) {
		Scoreboard scoreboard = ScoreboardLib.createScoreboard(player).setHandler(new ScoreboardHandler() {

			private final HighlightedString highlighted = new HighlightedString("Survival", "&6", "&e");

			@Override
			public String getTitle(Player player) {
				return Strings.format(highlighted.next());
			}

			@Override
			public List<Entry> getEntries(Player player) {
				return formatScoreboard(player);
			}
		}).setUpdateInterval(20L);

		scoreboard.activate();
		scoreboards.add(scoreboard);
	}

	public void removeScoreboard(Player player) {
		for (Scoreboard board : scoreboards) {
			if (board.getHolder().equals(player)) {
				scoreboards.remove(board);
				board.deactivate();
				return;
			}
		}
	}

	public void stopAllScoreboards() {
		scoreboards.forEach(Scoreboard::deactivate);
		scoreboards.clear();
	}

	private List<Entry> formatScoreboard(Player player) {
		final EntryBuilder builder = new EntryBuilder();

		for (String line : plugin.getConfig().getStringList("Scoreboard.Content")) {
			line = formatScoreboardLine(line, player);

			if (line.contains("%blank%")) break;
			if (line.contains("%check%") && plugin.getServer().getOnlinePlayers().size() == 1) continue;

			builder.next(line.replace("%check%", ""));
		}

		return builder.build();
	}

	private String formatScoreboardLine(String line, Player player) {
		String formattedLine = line;

		final List<Player> players = new ArrayList<>(plugin.getServer().getOnlinePlayers());
		players.remove(player);

		int i = 1, size = players.size();

		final Location location = player.getLocation();

		formattedLine = StringUtils.replace(formattedLine, "%x%", Integer.toString(location.getBlockX()));
		formattedLine = StringUtils.replace(formattedLine, "%y%", Integer.toString(location.getBlockY()));
		formattedLine = StringUtils.replace(formattedLine, "%z%", Integer.toString(location.getBlockZ()));

		for (Player p : players) {
			formattedLine = StringUtils.replace(formattedLine, "%player_" + i + "%", p.getName());
			formattedLine = StringUtils.replace(formattedLine, "%player_" + i + "_direction%", Utils.getCardinalDirection(player, p));
			formattedLine = StringUtils.replace(formattedLine, "%player_" + i + "_distance%", Integer.toString((int) p.getLocation().distance(player.getLocation())));
			formattedLine = StringUtils.replace(formattedLine, "%player_" + i++ + "_health%", Integer.toString((int) p.getHealth()));
		}

		return Strings.format(formattedLine);
	}
}