package com.devarakaadu.sentinel.data;

public class SpeciesResult {
    private final String commonName;
    private final String scientificName;
    private final String classification;
    private final String ecologicalImportance;
    private final String recommendation;

    public SpeciesResult(
            String commonName,
            String scientificName,
            String classification,
            String ecologicalImportance,
            String recommendation
    ) {
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.classification = classification;
        this.ecologicalImportance = ecologicalImportance;
        this.recommendation = recommendation;
    }

    public String getCommonName() { return commonName; }
    public String getScientificName() { return scientificName; }
    public String getClassification() { return classification; }
    public String getEcologicalImportance() { return ecologicalImportance; }
    public String getRecommendation() { return recommendation; }
}
