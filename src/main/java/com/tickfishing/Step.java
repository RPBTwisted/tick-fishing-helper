package com.tickfishing;

/**
 * One click in the 3-tick cycle, in the order the player must perform them.
 */
enum Step
{
	KNIFE("Click knife"),
	LOG("Use knife on log"),
	// Herb and tar can be combined in either click order, so both clicks of
	// the pair map onto this same step and it appears twice in the sequence.
	MIX("Combine herb + tar"),
	FISH("Use knife on fish"),
	EAT("Eat roe/caviar"),
	SPOT("Click fishing spot"),
	// Drop mode only: fish are dropped whole, cutting is exclusive to eat mode
	DROP("Drop fish");

	private final String instruction;

	Step(String instruction)
	{
		this.instruction = instruction;
	}

	String instruction()
	{
		return instruction;
	}
}
