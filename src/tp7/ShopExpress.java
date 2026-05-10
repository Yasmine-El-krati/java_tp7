package tp7;
public class ShopExpress {

    // Paiement securise
    public double effectuerPaiement(double montant, double solde) {
        if (montant <= 0) {
            throw new IllegalArgumentException(
                "Le montant doit etre superieur a zero : " + montant);
        }
        if (montant > solde) {
            throw new ArithmeticException(
                "Solde insuffisant. Solde=" + solde + ", Montant=" + montant);
        }
        return solde - montant;
    }

    //  Lecture locale
    public double lireMontant(String valeur) {
        double montant;
        try {
            montant = Double.parseDouble(valeur);
        } catch (NumberFormatException e) {
            System.out.println("[ERREUR] Format invalide : " + valeur);
            return 0.0;
        }
        if (montant < 0) {
            throw new IllegalArgumentException("Montant negatif : " + montant);
        }
        return montant;
    }

    //  Propagation
    public double lireMontantPropage(String valeur)
            throws NumberFormatException, IllegalArgumentException {
        double montant = Double.parseDouble(valeur);
        if (montant < 0) {
            throw new IllegalArgumentException("Montant negatif : " + montant);
        }
        return montant;
    }

    // Tableau de transactions
    public double lireTransaction(double[] tab, int index) {
        return tab[index];
    }
    }
