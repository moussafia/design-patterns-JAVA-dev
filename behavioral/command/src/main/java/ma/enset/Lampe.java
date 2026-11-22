package ma.enset;

// Receiver : fait le vrai travail
public class Lampe {

    private int luminosite = 50; // de 0 à 100
    void allumer() { System.out.println("💡 Lampe allumée"); }
    void eteindre() { System.out.println("🌑 Lampe éteinte"); }

    public int getLuminosity() {
        return luminosite;
    }

    public void setLuminosity(int luminosity) {
        this.luminosite = Math.max(0, Math.min(luminosity, 100));
        System.out.println("🔆 Luminosité : " + luminosite + "%");
    }
}
