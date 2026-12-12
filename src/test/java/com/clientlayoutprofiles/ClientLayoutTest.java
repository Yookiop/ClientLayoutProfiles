package com.clientlayoutprofiles;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ClientLayoutTest
{
	@Test
	public void mapsGameLayoutsToSettingsValues()
	{
		assertEquals(0, ClientLayout.FIXED_CLASSIC.getVarbitValue());
		assertEquals(1, ClientLayout.FIXED_MODERN.getVarbitValue());
		assertEquals(2, ClientLayout.RESIZABLE_CLASSIC.getVarbitValue());
		assertEquals(3, ClientLayout.RESIZABLE_MODERN.getVarbitValue());
		assertEquals(-1, ClientLayout.DO_NOT_APPLY.getVarbitValue());
	}
}
