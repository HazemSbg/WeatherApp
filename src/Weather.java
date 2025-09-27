import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Weather {
    private Main main;
    private weatherDescription[] weather;

    // Getters
    public Main getMain() {
        return this.main;
    }
    public weatherDescription[] getWeather() {
        return this.weather;
    }

    // Setters
    public void setMain(Main main) {
        this.main = main;
    }
    public void setWeather(weatherDescription[] weather) {
        this.weather = weather;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    // Main Class
    public static class Main {
        // Attributes
        private double temp;
        private double temp_min;
        private double temp_max;

        // Getters
        public double getTemp() {
            return this.temp;
        }
        public double getTemp_min() {
            return this.temp_min;
        }
        public double getTemp_max() {
            return this.temp_max;
        }

        // Setters
        public void setTemp(double temp) {
            this.temp = temp;
        }
        public void setTemp_min(double temp_min) {
            this.temp_min = temp_min;
        }
        public void setTemp_max(double temp_max) {
            this.temp_max = temp_max;
        }
    }
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class weatherDescription {
        // Attributes
        private String description;

        // Getters
        public String getDescription() {
            return this.description;
        }

        // Setters
        public void setDescription(String description) {
            this.description = description;
        }


    }
}
