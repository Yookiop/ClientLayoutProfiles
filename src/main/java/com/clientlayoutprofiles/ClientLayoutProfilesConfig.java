package com.clientlayoutprofiles;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("clientLayoutProfiles")
public interface ClientLayoutProfilesConfig extends Config
{
	@ConfigItem(
		keyName = "layout",
		name = "Game client layout",
		description = "Layout to apply after login for this RuneLite configuration profile.",
		position = 1
	)
	default ClientLayout layout()
	{
		return ClientLayout.DO_NOT_APPLY;
	}
}
