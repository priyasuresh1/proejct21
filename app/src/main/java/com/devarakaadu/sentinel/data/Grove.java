package com.devarakaadu.sentinel.data;

public class Grove {
    private final String name;
    private final String district;
    private final String type;
    private final String deity;
    private final double latitude;
    private final double longitude;
    private final String traditionalBelief;
    private final String scientificFact;
    private final String biodiversity;
    private final String conservationNeed;

    public Grove(
            String name,
            String district,
            String type,
            String deity,
            double latitude,
            double longitude,
            String traditionalBelief,
            String scientificFact,
            String biodiversity,
            String conservationNeed
    ) {
        this.name = name;
        this.district = district;
        this.type = type;
        this.deity = deity;
        this.latitude = latitude;
        this.longitude = longitude;
        this.traditionalBelief = traditionalBelief;
        this.scientificFact = scientificFact;
        this.biodiversity = biodiversity;
        this.conservationNeed = conservationNeed;
    }

    public String getName() { return name; }
    public String getDistrict() { return district; }
    public String getType() { return type; }
    public String getDeity() { return deity; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public String getTraditionalBelief() { return traditionalBelief; }
    public String getScientificFact() { return scientificFact; }
    public String getBiodiversity() { return biodiversity; }
    public String getConservationNeed() { return conservationNeed; }
}
