import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

    public abstract class Employe implements IPaye {
        protected int id;
        protected String nom;
        protected String email;
        protected String departement;
        protected LocalDate dateEmbauche;

        public Employe(int id, String nom, String email, String departement, LocalDate dateEmbauche) {
            this.id = id;
            this.nom = nom;
            this.email = email;
            this.departement = departement;
            this.dateEmbauche = dateEmbauche;
        }

        public int getAnciennete() {
            return (int) ChronoUnit.YEARS.between(this.dateEmbauche, LocalDate.now());
        }

        @Override
        public double calculerPrimeAnciennete() {
            int anciennete = getAnciennete();
            double brut = calculerSalaireBrut();

            if (anciennete < 2) return 0;
            if (anciennete <= 5) return brut * 0.05;
            return brut * 0.10;
        }

        @Override
        public double calculerNetAPayer() {
            double totalBrut = calculerSalaireBrut() + calculerPrimeAnciennete();
            return totalBrut - calculerCharges(0.20);
        }
    }

