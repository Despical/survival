package me.despical.survival.user;

import me.despical.survival.Main;
import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * @author Despical
 * <p>
 * Created at 31.01.2023
 */
public class UserManager {

	private final Set<User> users;

	public UserManager() {
		this.users = new HashSet<>();
	}

	public User addUser(Player player) {
		final User user = new User(player);

		this.users.add(user);
		return user;
	}

	public User getUser(Player player) {
		final UUID uuid = player.getUniqueId();

		for (User user : users) {
			if (user.getUniqueId().equals(uuid)) {
				return user;
			}
		}

		return this.addUser(player);
	}

	public void removeUser(Player player) {
		this.users.remove(this.getUser(player));
	}

	public Set<User> getUsers() {
		return users;
	}
}