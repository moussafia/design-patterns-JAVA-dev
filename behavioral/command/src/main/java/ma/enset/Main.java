package ma.enset;

public class Main {
    public static void main(String[] args) {

        Telecommande telecommande = new Telecommande();
        Lampe lampe = new Lampe();
        telecommande.appuyer(new AllumerCommand(lampe));   // 💡 Lampe allumée
        telecommande.appuyer(new EteindreCommand(lampe));  // 🌑 Lampe éteinte
        telecommande.annulerDerniere();                     // 💡 Lampe allumée (undo)

        telecommande.appuyer(new AugmenterLuminositeCommande(lampe, 30));
        telecommande.appuyer(new AugmenterLuminositeCommande(lampe, 20));
        telecommande.annulerDerniere();
        telecommande.annulerDerniere();

    }
}