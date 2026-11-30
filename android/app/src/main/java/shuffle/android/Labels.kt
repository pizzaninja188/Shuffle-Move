package shuffle.android

import shuffle.fwk.data.Species

/**
 * Recognition labels are Shuffle Move species names, plus the mega form's name (from species data,
 * e.g. "Mega_Charizard_xs" for Charizard_sx) for the team's mega slot: it looks different on the
 * board but is the same species to the simulator, with mega progress full.
 */
object Labels {
    /** Blocks and empty cells the recognizer always looks for. */
    val SPECIALS: List<String> = listOf(Species.AIR.name, Species.WOOD.name, Species.METAL.name, Species.COIN.name)

    /**
     * Whether a cell showing [label] can be under a barrier. Matches the simulator's
     * `Species.isFreezable`: only empty cells and the Freeze marker cannot; blocks and coins can.
     */
    fun canFreeze(label: String) = label != Species.AIR.name && label != Species.FREEZE.name

    /** All labels to look for: the team, its mega form, stage disruptions, then blocks. */
    fun forTeam(names: List<String>, megaLabel: String?, disruptions: List<String> = emptyList()): List<String> {
        val out = LinkedHashSet<String>(names)
        if (megaLabel != null) out += megaLabel
        out += disruptions
        out += SPECIALS
        return out.toList()
    }
}
