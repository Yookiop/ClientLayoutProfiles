package com.clientlayoutprofiles;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class ClientLayoutProfilesPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(ClientLayoutProfilesPlugin.class);
		RuneLite.main(args);
	}
}
