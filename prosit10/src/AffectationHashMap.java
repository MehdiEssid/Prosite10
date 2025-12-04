public class AffectationHashMap {
}
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class AffectationHashMap {


    private HashMap<Employe, Departement> affectations;

    public AffectationHashMap() {
        this.affectations = new HashMap<>();
    }


    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e)) {
            Departement existant = affectations.get(e);
            if (!existant.equals(d)) {
                System.out.println("⚠️ L'employé " + e +
                        " est déjà affecté au département : " + existant +
                        ". Affectation refusée vers : " + d);
            } else {
                System.out.println("ℹ️ L'employé " + e +
                        " est déjà affecté à ce même département : " + d);
            }
        } else {
            affectations.put(e, d);
            System.out.println("✅ Affectation ajoutée : " + e + " → " + d);
        }
    }


    public void afficherEmployesEtDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucune affectation.");
            return;
        }

        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }


    public void supprimerEmploye(Employe e) {
        Departement removed = affectations.remove(e);
        if (removed != null) {
            System.out.println("✅ Employé supprimé : " + e +
                    " (département : " + removed + ")");
        } else {
            System.out.println("❌ Employé introuvable : " + e);
        }
    }


    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e) && affectations.get(e).equals(d)) {
            affectations.remove(e);
            System.out.println("✅ Affectation supprimée : " + e + " → " + d);
        } else {
            System.out.println("❌ Aucune affectation " + e + " → " + d + " trouvée.");
        }
    }


    public void afficherEmployes() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun employé.");
            return;
        }

        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }


    public void afficherDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun département.");
            return;
        }

        Set<Departement> departements = new HashSet<>(affectations.values());
        for (Departement d : departements) {
            System.out.println(d);
        }
    }


    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }


    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }


    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> treeMap = new TreeMap<>();
        treeMap.putAll(affectations);
        return treeMap;
    }
}
