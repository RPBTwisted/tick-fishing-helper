package com.tickfishing;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.util.List;
import javax.inject.Inject;
import net.runelite.client.ui.overlay.OverlayPanel;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.components.LineComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

class TickFishingOverlay extends OverlayPanel
{
	private static final Color DONE_COLOR = new Color(140, 140, 140);

	private final TickFishingPlugin plugin;
	private final TickFishingConfig config;

	@Inject
	TickFishingOverlay(TickFishingPlugin plugin, TickFishingConfig config)
	{
		super(plugin);
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.TOP_CENTER);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!plugin.shouldShowOverlays())
		{
			return null;
		}

		int len = plugin.cycleLength();
		int tick = plugin.getTickInCycle();

		String title;
		Color titleColor;
		if (!plugin.isSynced())
		{
			title = "3T Fishing - waiting";
			titleColor = Color.LIGHT_GRAY;
		}
		else
		{
			title = "Tick " + (tick + 1) + " / " + len;
			titleColor = tick == 0 ? config.actionColor() : config.secondaryColor();
		}

		panelComponent.getChildren().add(TitleComponent.builder()
			.text(title)
			.color(titleColor)
			.build());

		String alert = plugin.activeAlert();
		if (alert != null)
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left("! " + alert)
				.leftColor(Color.RED)
				.build());
		}

		String missing = plugin.missingSupplies();
		if (missing != null)
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left("! " + missing)
				.leftColor(Color.RED)
				.build());
		}

		if (plugin.eatSoon())
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left("Eat mode soon: " + plugin.getRoeCount() + "/" + config.roeThreshold() + " roe")
				.leftColor(config.eatWarningColor())
				.build());
		}

		if (plugin.isSynced())
		{
			// Pip row showing position in the cycle, e.g. O - -
			StringBuilder pips = new StringBuilder();
			for (int i = 0; i < len; i++)
			{
				pips.append(i == tick ? 'O' : '-');
				if (i < len - 1)
				{
					pips.append(' ');
				}
			}
			panelComponent.getChildren().add(TitleComponent.builder()
				.text(pips.toString())
				.color(titleColor)
				.build());
		}

		if (config.showClickSequence())
		{
			List<Step> sequence = plugin.getSequence();
			int stepIndex = plugin.getStepIndex();

			if (stepIndex >= sequence.size())
			{
				int ticksLeft = plugin.cycleLength() - plugin.getTickInCycle();
				panelComponent.getChildren().add(LineComponent.builder()
					.left("On tick - next cycle in " + ticksLeft)
					.leftColor(Color.WHITE)
					.build());
			}
			else
			{
				for (int i = 0; i < sequence.size(); i++)
				{
					Color color;
					String prefix;
					if (i < stepIndex)
					{
						color = DONE_COLOR;
						prefix = "* ";
					}
					else if (i == stepIndex)
					{
						color = config.actionColor();
						prefix = "> ";
					}
					else
					{
						color = Color.WHITE;
						prefix = "   ";
					}
					panelComponent.getChildren().add(LineComponent.builder()
						.left(prefix + sequence.get(i).instruction())
						.leftColor(color)
						.build());
				}
			}
		}

		if (config.showRhythm() && !plugin.getRecentIntervals().isEmpty())
		{
			List<Integer> intervals = plugin.getRecentIntervals();
			StringBuilder history = new StringBuilder();
			for (int interval : intervals)
			{
				if (history.length() > 0)
				{
					history.append(' ');
				}
				history.append(interval);
			}
			boolean lastOnTick = intervals.get(intervals.size() - 1) % plugin.cycleLength() == 0;
			panelComponent.getChildren().add(LineComponent.builder()
				.left(history.toString())
				.leftColor(lastOnTick ? Color.GREEN : Color.RED)
				.right("x" + plugin.getRhythmStreak())
				.rightColor(Color.WHITE)
				.build());
		}

		panelComponent.setPreferredSize(new Dimension(180, 0));
		return super.render(graphics);
	}
}
