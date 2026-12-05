import java.util.Observable;
import java.util.Observer;

// Weather Station
class WeatherStation extends Observable {

    private float temperature;
    private float humidity;
    private float pressure;

    // Called when measurements change
    public void measurementsChanged() {
        setChanged();
        notifyObservers();
    }

    // Set weather measurements
    public void setMeasurement(float temperature,
                               float humidity,
                               float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;

        measurementsChanged();
    }

    // Get temperature
    public float getTemperature() {
        return temperature;
    }

    // Get humidity
    public float getHumidity() {
        return humidity;
    }

    // Get pressure
    public float getPressure() {
        return pressure;
    }
}

// Observer class
class WeatherDisplay implements Observer {

    private WeatherStation weatherStation;

    public WeatherDisplay(WeatherStation weatherStation) {
        this.weatherStation = weatherStation;
        weatherStation.addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg) {
        System.out.println("Weather Update:");
        System.out.println("Temperature: "
                + weatherStation.getTemperature() + " °C");
        System.out.println("Humidity: "
                + weatherStation.getHumidity() + " %");
        System.out.println("Pressure: "
                + weatherStation.getPressure() + " hPa");
        System.out.println();
    }
}

// Main class
public class WeatherStations {
    public static void main(String[] args) {

        // Create weather station
        WeatherStation station = new WeatherStation();

        // Register observer
        WeatherDisplay display = new WeatherDisplay(station);

        // Set first measurements
        station.setMeasurement(25.5f, 65.0f, 1013.2f);

        // Set updated measurements
        station.setMeasurement(28.0f, 70.0f, 1010.5f);
    }
}