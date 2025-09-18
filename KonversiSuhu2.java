package Suhu;

/**
 *
 * @author ASUS
 */
public class KonversiSuhu2 extends KonversiSuhu {
    void fahrenheitToReamur(double fahrenheit) {
        double celcius = (fahrenheit - 32) * 5/9;
        double Reamur = celcius * 4/5;
        System.out.println(fahrenheit + "°F = " + Reamur + "°R");
    }
}