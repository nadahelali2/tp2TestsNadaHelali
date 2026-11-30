package ma.emsi.nadahelali;

import ma.emsi.nadahelali.outil.meteo.MeteoTool;

public class TestMeteo {

    public static void main(String[] args) {

        MeteoTool meteo = new MeteoTool();

        boolean pluie = meteo.isPluiePrevue(
                34.02, -6.83, 2, 3);

        System.out.println("Pluie prévue à Rabat : " + pluie);
    }
}