package com.tickfishing;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup("tickfishing")
public interface TickFishingConfig extends Config
{
	enum TimerMethod
	{
		KNIFE_LOG("Knife + log"),
		HERB_TAR("Herb + tar");

		private final String name;

		TimerMethod(String name)
		{
			this.name = name;
		}

		@Override
		public String toString()
		{
			return name;
		}
	}

	@ConfigItem(
		keyName = "timerMethod",
		name = "Timer method",
		description = "How you delay the skilling timer each cycle",
		position = 0
	)
	default TimerMethod timerMethod()
	{
		return TimerMethod.KNIFE_LOG;
	}

	@ConfigItem(
		keyName = "eatRoe",
		name = "Eat roe/caviar",
		description = "Once your roe/caviar stack reaches the threshold, eating it replaces the knife-log step",
		position = 1
	)
	default boolean eatRoe()
	{
		return false;
	}

	@Range(min = 1, max = 1000)
	@ConfigItem(
		keyName = "roeThreshold",
		name = "Roe/caviar threshold",
		description = "Start eating once you have at least this much roe + caviar",
		position = 2
	)
	default int roeThreshold()
	{
		return 10;
	}

	@ConfigItem(
		keyName = "showEatWarning",
		name = "Warn before eat mode",
		description = "Highlight your roe/caviar stack and show a note shortly before eating replaces the timer step",
		position = 3
	)
	default boolean showEatWarning()
	{
		return true;
	}

	@Range(min = 2, max = 5)
	@ConfigItem(
		keyName = "cycleLength",
		name = "Cycle length",
		description = "Ticks per catch attempt: 3 for 3-tick barbarian/fly fishing, 2 for 2-tick methods",
		position = 4
	)
	default int cycleLength()
	{
		return 3;
	}

	@Range(min = 4, max = 50)
	@ConfigItem(
		keyName = "idleTimeout",
		name = "Idle timeout (ticks)",
		description = "Pause the metronome after this many ticks without a Fishing XP drop",
		position = 5
	)
	default int idleTimeout()
	{
		return 12;
	}

	@ConfigItem(
		keyName = "showClickSequence",
		name = "Show click sequence",
		description = "List every click of the current cycle in the overlay, with the next one highlighted",
		position = 6
	)
	default boolean showClickSequence()
	{
		return true;
	}

	@ConfigItem(
		keyName = "highlightInventory",
		name = "Highlight inventory items",
		description = "Highlight the item to click next; the following item gets a dimmer outline",
		position = 7
	)
	default boolean highlightInventory()
	{
		return true;
	}

	@ConfigItem(
		keyName = "highlightFishingSpots",
		name = "Highlight fishing spots",
		description = "Outline fishing spots; the outline uses the action color when the spot is your next click",
		position = 8
	)
	default boolean highlightFishingSpots()
	{
		return true;
	}

	@ConfigItem(
		keyName = "tickSound",
		name = "Tick sound",
		description = "Play a metronome sound each game tick, with a different sound on the action tick",
		position = 9
	)
	default boolean tickSound()
	{
		return true;
	}

	@Range(min = 0, max = 127)
	@ConfigItem(
		keyName = "soundVolume",
		name = "Sound volume",
		description = "Volume of the tick sounds (0-127)",
		position = 10
	)
	default int soundVolume()
	{
		return 96;
	}

	@Alpha
	@ConfigItem(
		keyName = "actionColor",
		name = "Action color",
		description = "Color for the click you should make right now",
		position = 11
	)
	default Color actionColor()
	{
		return new Color(0, 255, 0, 255);
	}

	@Alpha
	@ConfigItem(
		keyName = "secondaryColor",
		name = "Secondary color",
		description = "Color for the upcoming click and idle fishing spot outlines",
		position = 12
	)
	default Color secondaryColor()
	{
		return new Color(255, 160, 0, 255);
	}

	@Alpha
	@ConfigItem(
		keyName = "eatWarningColor",
		name = "Eat warning color",
		description = "Color for the roe/caviar threshold indicator before eat mode kicks in",
		position = 13
	)
	default Color eatWarningColor()
	{
		return new Color(0, 255, 255, 255);
	}

	@ConfigItem(
		keyName = "showRhythm",
		name = "Show rhythm history",
		description = "Show the tick gaps between your recent catches (3 = on tick) and your on-tick streak",
		position = 14
	)
	default boolean showRhythm()
	{
		return true;
	}
}
