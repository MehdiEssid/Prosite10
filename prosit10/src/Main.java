public class Main {
    public static void main(String[] args) {

        Departement d1 = new Departement(1, "Informatique", 10);
        Departement d2 = new Departement(2, "RH", 5);

        Employe e1 = new Employe(100, "Dupont", "Jean");
        Employe e2 = new Employe(101, "Martin", "Sara");

        // Test gestion départements
        DepartementHashSet gestionDep = new DepartementHashSet();
        gestionDep.ajouterDepartement(d1);
        gestionDep.ajouterDepartement(d2);
        gestionDep.afficherDepartements();
        gestionDep.trierDepartementsParId();
        gestionDep.trierDepartementsParNomEtNombreEmployes();

        System.out.println("\n=== Gestion des affectations ===");
        AffectationHashMap aff = new AffectationHashMap();

        // Ajout d'affectations
        aff.ajouterEmployeDepartement(e1, d1);
        aff.ajouterEmployeDepartement(e2, d2);

        // Tentative d'ajouter le même employé dans un autre département
        aff.ajouterEmployeDepartement(e1, d2);  // tu verras le comportement

        // Affichages
        System.out.println("\nAffectations :");
        aff.afficherEmployesEtDepartements();

        System.out.println("\nEmployés :");
        aff.afficherEmployes();

        System.out.println("\nDépartements :");
        aff.afficherDepartements();

        // Tri
        System.out.println("\nTreeMap triée par id d'employé :");
        System.out.println(aff.trierMap());
    }
}
