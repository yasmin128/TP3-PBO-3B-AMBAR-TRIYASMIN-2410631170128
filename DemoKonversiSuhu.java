package Suhu;

/**
 *
 * @author ASUS
 */
public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu2 konversi = new KonversiSuhu2();
        
        konversi.celciusToFahrenheit(30);
        konversi.celciusToReamur(19);
        konversi.fahrenheitToReamur(50);
    } 
}
