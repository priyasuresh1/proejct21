package com.devarakaadu.sentinel.data;

import java.util.Arrays;
import java.util.List;

public class GroveRepository {
    public static List<Grove> groves() {
        return Arrays.asList(
                new Grove(
                        "Kudremukh Devara Kaadu",
                        "Chikkamagaluru",
                        "Kaadu",
                        "Forest guardian spirit",
                        13.1267,
                        75.2551,
                        "Village elders describe the grove as a living temple where old trees are never cut before ritual permission.",
                        "High-canopy evergreen patches slow runoff, cool the valley, and protect stream origins.",
                        "Wild pepper, ficus, cane clusters, orchids, amphibians, pollinators",
                        "Watch for trail litter and unmarked clearing near the stream edge."
                ),
                new Grove(
                        "Kodagu Ayyappa Bana",
                        "Kodagu",
                        "Bana",
                        "Ayyappa",
                        12.3375,
                        75.8069,
                        "Sacred paths are entered quietly during festivals, keeping hunting and tree cutting taboo.",
                        "The grove links coffee estates with remnant forest, helping birds and small mammals move between habitats.",
                        "Medicinal shrubs, native figs, mosses, hornbills, butterflies",
                        "Report plastic dumping and broken boundary stones."
                ),
                new Grove(
                        "Udupi Naga Bana",
                        "Udupi",
                        "Naga Bana",
                        "Naga deity",
                        13.3409,
                        74.7421,
                        "Serpent worship preserves undisturbed soil mounds, water pools, and dense shade.",
                        "Moist coastal groves recharge shallow wells and preserve rare understory plants.",
                        "Pandanus, wild turmeric, ferns, skinks, frogs, dragonflies",
                        "Watch for construction debris and blocked water channels."
                ),
                new Grove(
                        "Sirsi Kans Forest",
                        "Uttara Kannada",
                        "Kan",
                        "Village deity",
                        14.6197,
                        74.8355,
                        "Families gather for seasonal offerings and pass down stories of the grove as a protector of rain.",
                        "Lateritic evergreen forest fragments store carbon and shelter endemic Western Ghats species.",
                        "Dipterocarp saplings, myristica swamp plants, orchids, cicadas, bees",
                        "Report illegal tree cutting, fire lines, or invasive weeds."
                ),
                new Grove(
                        "Malenadu Chowdi Kaadu",
                        "Shivamogga",
                        "Kaavu",
                        "Chowdi",
                        13.9299,
                        75.5681,
                        "The grove is treated as a place of oath and memory, protecting old trees through community rules.",
                        "Dense leaf litter builds soil, supports fungi, and keeps nearby farms cooler in summer.",
                        "Terminalia, wild jasmine, medicinal herbs, myna birds, soil fungi",
                        "Report firewood extraction and grazing damage."
                )
        );
    }

    public static List<SpeciesResult> species() {
        return Arrays.asList(
                new SpeciesResult(
                        "Sacred fig",
                        "Ficus religiosa",
                        "Kingdom Plantae, Family Moraceae",
                        "Keystone fig species supporting birds, bats, insects, and shaded microhabitats.",
                        "Protect roots from paving and record fruiting season observations."
                ),
                new SpeciesResult(
                        "Wild turmeric",
                        "Curcuma aromatica",
                        "Kingdom Plantae, Family Zingiberaceae",
                        "Seasonal herb that supports pollinators and indicates healthy moist soil.",
                        "Avoid uprooting rhizomes; photograph and leave plants in place."
                ),
                new SpeciesResult(
                        "Cane orchid",
                        "Dendrobium macrostachyum",
                        "Kingdom Plantae, Family Orchidaceae",
                        "Epiphytic orchid that depends on old trees and clean humid air.",
                        "Do not collect flowers; report host-tree cutting immediately."
                ),
                new SpeciesResult(
                        "Indian gooseberry",
                        "Phyllanthus emblica",
                        "Kingdom Plantae, Family Phyllanthaceae",
                        "Fruit tree used in traditional medicine and valued by birds and mammals.",
                        "Harvest lightly and leave fruit for wildlife regeneration."
                )
        );
    }
}
