package com.clientlayoutprofiles;

public enum ClientLayout
{
	DO_NOT_APPLY(-1, "Do not apply"),
	FIXED_CLASSIC(0, "Fixed - Classic layout"),
	FIXED_MODERN(1, "Fixed - Modern layout"),
	RESIZABLE_CLASSIC(2, "Resizable - Classic layout"),
	RESIZABLE_MODERN(3, "Resizable - Modern layout");

	private final int varbitValue;
	private final String label;

	ClientLayout(int varbitValue, String label)
	{
		this.varbitValue = varbitValue;
		this.label = label;
	}

	public int getVarbitValue()
	{
		return varbitValue;
	}

	@Override
	public String toString()
	{
		return label;
	}
}
