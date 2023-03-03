package me.despical.survival.events;

import me.despical.commons.util.Strings;
import me.despical.survival.Main;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * @author Despical
 * <p>
 * Created at 31.01.2023
 */
public class Events implements Listener {

	private final Main plugin;

	public Events(Main plugin) {
		this.plugin = plugin;
		this.plugin.getServer().getPluginManager().registerEvents(this, plugin);
	}

	@EventHandler
	public void onJoin(PlayerJoinEvent event) {
		final Player player = event.getPlayer();

		plugin.getScoreboardManager().createScoreboard(player);
		plugin.getUserManager().addUser(player);
	}

	@EventHandler
	public void onQuit(PlayerQuitEvent event) {
		final Player player = event.getPlayer();

		plugin.getScoreboardManager().removeScoreboard(player);
		plugin.getUserManager().removeUser(player);
	}

	@EventHandler
	public void onDamageEvent(EntityDamageByEntityEvent event) {
		if (!(event.getEntity() instanceof LivingEntity entity)) return;
		if (!(event.getDamager() instanceof Player)) return;

		entity.setCustomNameVisible(true);

		final int health = (int) entity.getHealth();

		entity.setCustomName(Strings.format(health <= 0 ? "" : "&a" + health + "&c❤"));
	}
}