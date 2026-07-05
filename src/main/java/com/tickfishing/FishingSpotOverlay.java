package com.tickfishing;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Shape;
import javax.inject.Inject;
import net.runelite.api.NPC;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayUtil;

class FishingSpotOverlay extends Overlay
{
	private final TickFishingPlugin plugin;
	private final TickFishingConfig config;

	@Inject
	FishingSpotOverlay(TickFishingPlugin plugin, TickFishingConfig config)
	{
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_SCENE);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!config.highlightFishingSpots())
		{
			return null;
		}

		Color color = plugin.currentStep() == Step.SPOT
			? config.actionColor()
			: config.secondaryColor();

		for (NPC npc : plugin.getFishingSpots())
		{
			Shape hull = npc.getConvexHull();
			if (hull != null)
			{
				OverlayUtil.renderPolygon(graphics, hull, color);
			}
		}
		return null;
	}
}
