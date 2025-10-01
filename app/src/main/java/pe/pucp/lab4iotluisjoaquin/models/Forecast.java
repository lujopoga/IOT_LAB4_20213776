package pe.pucp.lab4iotluisjoaquin.models;

public class Forecast {
    private String date;
    private double maxTempC;
    private double minTempC;
    private String conditionText;
    private String locationName;
    private int locationId;

    public Forecast() {}

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public double getMaxTempC() { return maxTempC; }
    public void setMaxTempC(double maxTempC) { this.maxTempC = maxTempC; }

    public double getMinTempC() { return minTempC; }
    public void setMinTempC(double minTempC) { this.minTempC = minTempC; }

    public String getConditionText() { return conditionText; }
    public void setConditionText(String conditionText) { this.conditionText = conditionText; }

    public String getLocationName() { return locationName; }
    public void setLocationName(String locationName) { this.locationName = locationName; }

    public int getLocationId() { return locationId; }
    public void setLocationId(int locationId) { this.locationId = locationId; }
}