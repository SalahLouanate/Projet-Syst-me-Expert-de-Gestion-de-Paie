import java.time.LocalDate;

public class EmployeHoraire extends Employe {
    private double tauxHoraire;
    private double heuresTravaillees;

    public EmployeHoraire(int id, String nom, String email, String departement, LocalDate dateEmbauche, double tauxHoraire, double heuresTravaillees) {
        super(id, nom, email, departement, dateEmbauche);
        this.tauxHoraire = tauxHoraire;
        this.heuresTravaillees = heuresTravaillees;
    }

    @Override
    public double calculerSalaireBrut() {
        if (heuresTravaillees <= 180) {
            return heuresTravaillees * tauxHoraire;
        } else {
            double heuresSup = heuresTravaillees - 180;
            return (180 * tauxHoraire) + (heuresSup * tauxHoraire * 1.5);
        }
    }
}