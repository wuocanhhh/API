package com.example.appi;

public class Thing {

    // Các thuộc tính của lớp Thing
    private int thingId;                    // ID của thing
    private String nameThing;               // Tên của thing
    private GeoParameters geoParameters;    // Các tham số geo của thing
    private String imageUrl;                // URL hình ảnh của thing
    private int agriAreaId;                 // ID khu vực nông nghiệp
    private String locationId;              // ID vị trí của thing
    private HistoricalStation[] historicalStations; // Mảng các HistoricalStation

    // Constructor
    public Thing() {
        // Constructor mặc định, có thể thêm vào nếu cần
    }

    // Getter và Setter cho thingId
    public int getThingId() {
        return thingId;
    }

    public void setThingId(int thingId) {
        this.thingId = thingId;
    }

    // Getter và Setter cho nameThing
    public String getNameThing() {
        return nameThing;
    }

    public void setNameThing(String nameThing) {
        this.nameThing = nameThing;
    }

    // Getter và Setter cho geoParameters
    public GeoParameters getGeoParameters() {
        return geoParameters;
    }

    public void setGeoParameters(GeoParameters geoParameters) {
        this.geoParameters = geoParameters;
    }

    // Getter và Setter cho imageUrl
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    // Getter và Setter cho agriAreaId
    public int getAgriAreaId() {
        return agriAreaId;
    }

    public void setAgriAreaId(int agriAreaId) {
        this.agriAreaId = agriAreaId;
    }

    // Getter và Setter cho locationId
    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    // Getter và Setter cho historicalStations
    public HistoricalStation[] getHistoricalStations() {
        return historicalStations;
    }

    public void setHistoricalStations(HistoricalStation[] historicalStations) {
        this.historicalStations = historicalStations;
    }

    @Override
    public String toString() {
        // Override toString để dễ dàng in ra thông tin của Thing
        StringBuilder sb = new StringBuilder();
        sb.append("Thing ID: ").append(thingId).append("\n");
        sb.append("Name: ").append(nameThing).append("\n");
        sb.append("Geo Parameters: ").append(geoParameters != null ? geoParameters.toString() : "N/A").append("\n");
        sb.append("Image URL: ").append(imageUrl).append("\n");
        sb.append("Agricultural Area ID: ").append(agriAreaId).append("\n");
        sb.append("Location ID: ").append(locationId).append("\n");

        if (historicalStations != null && historicalStations.length > 0) {
            sb.append("Historical Stations: \n");
            for (HistoricalStation station : historicalStations) {
                sb.append(station.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}
