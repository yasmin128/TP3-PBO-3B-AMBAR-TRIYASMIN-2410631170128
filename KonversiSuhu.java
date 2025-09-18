package Suhu;

/**
 *
 * @author ASUS
 */
public class KonversiSuhu {
    // Method to convert Celsius to Fahrenheit
    void celciusToFahrenheit(double celcius) {
        double fahrenheit = (celcius * 9/5) + 32;
        System.out.println(celcius + "°C = " + fahrenheit + "°F");
    }

    // Method to convert Celsius to Reamur
    void celciusToReamur(double celcius) {
        double Reamur = celcius * 4/5;
        System.out.println(celcius + "°C = " + Reamur + "°R");
    }
}