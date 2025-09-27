import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CityCoordinates {
    // Attributes
    private String name;
    private double lat;
    private double lon;
    private String country;


    // Getters
    public String getName() {
        return this.name;
    }
    public double getLat() {
        return this.lat;
    }
    public double getLon() {
        return this.lon;
    }
    public String getCountry() {
        return this.country;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setLat(double lat) {
        this.lat = lat;
    }
    public void setLon(double lon) {
        this.lon = lon;
    }
    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Name: " + this.getName() + "\nLat: "  + this.getLat() + "\nLon: " + this.getLon() + "\nCountry: " + this.getCountry();
    }
}
