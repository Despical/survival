package me.despical.survival;

import me.despical.survival.events.Events;
import me.despical.survival.scoreboard.ScoreboardManager;
import me.despical.survival.user.UserManager;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * @author Despical
 * <p>
 * Created at 31.01.2023
 */
public class Main extends JavaPlugin {

	private UserManager userManager;
	private ScoreboardManager scoreboardManager;

	@Override
	public void onEnable() {
		this.initializeClasses();

		new Commands(this);
	}

	@Override
	public void onDisable() {
		scoreboardManager.stopAllScoreboards();
	}

	private void initializeClasses() {
		this.saveDefaultConfig();

		this.userManager = new UserManager();
		this.scoreboardManager = new ScoreboardManager(this);

		new Events(this);
	}

	public UserManager getUserManager() {
		return userManager;
	}

	public ScoreboardManager getScoreboardManager() {
		return scoreboardManager;
	}
}