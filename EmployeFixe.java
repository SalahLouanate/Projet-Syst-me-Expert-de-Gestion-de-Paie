import java.time.LocalDate;

public class EmployeFixe extends Employe {
    private double salaireBase;
    private double primePerformance;

    public EmployeFixe(int id, String nom, String email, String departement, LocalDate dateEmbauche, double salaireBase, double primePerformance) {
        super(id, nom, email, departement, dateEmbauche);
        this.salaireBase = salaireBase;
        this.primePerformance = primePerformance;
    }

    @Override
    public double calculerSalaireBrut() {
        return salaireBase + primePerformance;
    }
}