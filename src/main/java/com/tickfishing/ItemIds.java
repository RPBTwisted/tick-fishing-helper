package com.tickfishing;

import java.util.Set;

final class ItemIds
{
	static final int KNIFE = 946;
	static final int SWAMP_TAR = 1939;
	static final int PESTLE_AND_MORTAR = 233;
	static final int ROE = 11324;
	static final int CAVIAR = 11326;

	// Clean low-level herbs usable for herb+tar: guam through irit
	static final Set<Integer> HERBS = Set.of(249, 251, 253, 255, 257, 2998, 259);

	// Normal, oak, willow, maple, yew, magic, mahogany, teak
	static final Set<Integer> LOGS = Set.of(1511, 1521, 1519, 1517, 1515, 1513, 6332, 6333);

	// Leaping trout, leaping salmon, leaping sturgeon
	static final Set<Integer> LEAPING_FISH = Set.of(11328, 11330, 11332);

	private ItemIds()
	{
	}
}
