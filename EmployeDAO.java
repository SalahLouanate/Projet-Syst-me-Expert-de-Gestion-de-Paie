import java.util.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;

public class EmployeDAO {

    public void save(Employe e) throws SQLException {
        String sql = "INSERT INTO employes (nom, email, departement, date_embauche, type, salaire_base, prime_performance, taux_horaire, heures_travaillees) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.nom);
            ps.setString(2, e.email);
            ps.setString(3, e.departement);
            ps.setDate(4, java.sql.Date.valueOf(e.dateEmbauche));

            if (e instanceof EmployeFixe) {
                ps.setString(5, "FIXE");
            } else {
                ps.setString(5, "HORAIRE");
            }

            ps.executeUpdate();
        }
    }

    public Map<String, Double> getMasseSalarialeParDept() throws SQLException {
        String sql = "SELECT departement, SUM(salaire_net) as total FROM employes GROUP BY departement";
        Map<String, Double> rapport = new HashMap<>();

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                rapport.put(rs.getString("departement"), rs.getDouble("total"));
            }
        }
        return rapport;
    }

    public void augmenterSalaireBase(double pourcentage) throws SQLException {
        String sql = "UPDATE employes SET salaire_base = salaire_base * (1 + ?) WHERE type = 'FIXE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, pourcentage / 100);
            ps.executeUpdate();
        }
    }

    public List<Employe> findAll() throws SQLException, InvalidWorkDataException {
        List<Employe> liste = new ArrayList<>();
        String sql = "SELECT * FROM employes";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String type = rs.getString("type");
                LocalDate date = rs.getDate("date_embauche").toLocalDate();

                if ("FIXE".equals(type)) {
                    liste.add(new EmployeFixe(rs.getInt("id"), rs.getString("nom"),
                            rs.getString("email"), rs.getString("departement"),
                            date, rs.getDouble("salaire_base"), rs.getDouble("prime_performance")));
                } else {
                    liste.add(new EmployeHoraire(rs.getInt("id"), rs.getString("nom"),
                            rs.getString("email"), rs.getString("departement"),
                            date, rs.getDouble("taux_horaire"), rs.getDouble("heures_travaillees")));
                }
            }
        }
        return liste;
    }
}