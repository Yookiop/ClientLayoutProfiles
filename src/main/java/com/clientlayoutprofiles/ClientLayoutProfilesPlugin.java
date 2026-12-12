package com.clientlayoutprofiles;

import com.google.inject.Provides;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.gameval.VarbitID;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@PluginDescriptor(
	name = "Client Layout Profiles",
	description = "Choose the OSRS game client layout for each RuneLite configuration profile",
	tags = {"account", "client", "layout", "profile"}
)
public class ClientLayoutProfilesPlugin extends Plugin
{
	private static final int LAYOUT_VARBIT = VarbitID.SETTINGS_INTERFACE_RESIZING;
	private static final String CONFIG_GROUP =
		ClientLayoutProfilesConfig.class.getAnnotation(ConfigGroup.class).value();

	@Inject
	private Client client;

	@Inject
	private ClientLayoutProfilesConfig config;

	private final AtomicBoolean layoutUpdatePending = new AtomicBoolean();

	@Override
	protected void startUp()
	{
		layoutUpdatePending.set(client.getGameState() == GameState.LOGGED_IN);
	}

	@Override
	protected void shutDown()
	{
		layoutUpdatePending.set(false);
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		if (event.getGameState() == GameState.LOGGED_IN)
		{
			layoutUpdatePending.set(true);
		}
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		if (client.getGameState() != GameState.LOGGED_IN || !layoutUpdatePending.getAndSet(false))
		{
			return;
		}

		ClientLayout layout = config.layout();
		int value = layout.getVarbitValue();

		if (value >= 0 && client.getVarbitValue(LAYOUT_VARBIT) != value)
		{
			client.setVarbit(LAYOUT_VARBIT, value);
		}
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (CONFIG_GROUP.equals(event.getGroup()) && "layout".equals(event.getKey()))
		{
			layoutUpdatePending.set(true);
		}
	}

	@Provides
	ClientLayoutProfilesConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(ClientLayoutProfilesConfig.class);
	}
}
