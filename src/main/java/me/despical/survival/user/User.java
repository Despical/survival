package me.despical.survival.user;

import org.bukkit.entity.Player;

import java.util.UUID;

/**
 * @author Despical
 * <p>
 * Created at 31.01.2023
 */
public record User(Player player) {

	public UUID getUniqueId() {
		return player.getUniqueId();
	}
}