package bowling;

public class Tour {

    
    protected int boulesLancees = 0;
    protected int numero;
    protected Tour suivant;
    protected int quillesAbattuesLancer1 = 0;
    protected int quillesAbattuesLancer2 = 0;
    
    
    protected Tour() {
        // constructeur utilisé seulement par LastTour
    }

    // Constructeur principal
    public Tour(int number, Tour next) {
        
        if (number < 1 || number > 9) {
            throw new IllegalArgumentException("Le numéro de tour doit être entre 1 et 9");
        }
        if (next == null) {
            throw new IllegalArgumentException("Un tour normal doit avoir un suivant");
        }
        numero = number;
        suivant = next;
    }


    public int getNumero() {
        return numero;
    }

    public int getBoulesLancees() {
        return boulesLancees;
    }

    public Tour getSuivant() {
        return suivant;
    }

    // je verifie si le tour est terminé
    public boolean estTermine() {
        return estUnStrike() || (boulesLancees == 2);
    }

    // Enregistrement d'un lancer
    void enregistreLancer(int combien) {
        
        if (combien < 0) {
            throw new IllegalArgumentException("Impossible d'avoir un score négatif");
        }
        if ((combien + quillesAbattuesLancer1) > 10) {
            throw new IllegalArgumentException("Maximum 10 quilles par tour dépassé");
        }
        if (boulesLancees >= 2) {
            throw new IllegalStateException("Ce tour est déjà complet");
        }

        boulesLancees++;
        if (boulesLancees == 1) {
            quillesAbattuesLancer1 = combien;
        } else {
            quillesAbattuesLancer2 = combien;
        }
    }

    // Vérification des strikes et spares
    boolean estUnStrike() {
        return quillesAbattuesLancer1 == 10;
    }

    boolean estUnSpare() {
        return !estUnStrike() && (quillesAbattuesLancer1 + quillesAbattuesLancer2) == 10;
    }

    // Calcul des bonus
    int bonusPourSpare() {
        return quillesAbattuesLancer1;
    }

    int bonusPourStrike() {
        if (estUnStrike()) {
            // Pour un strike, on prend les 2 lancers suivants
            return quillesAbattuesLancer1 + suivant.bonusPourSpare();
        } else {
            // Sinon juste les quilles de ce tour
            return quillesAbattuesLancer1 + quillesAbattuesLancer2;
        }
    }

    // Calcul récursif du score
    int scoreCumule() {
        int scoreDuTour;
        
        if (estUnStrike()) {
            scoreDuTour = 10 + suivant.bonusPourStrike();
        } else if (estUnSpare()) {
            scoreDuTour = 10 + suivant.bonusPourSpare();
        } else {
            scoreDuTour = quillesAbattuesLancer1 + quillesAbattuesLancer2;
        }
        
        // Appel récursif pour les tours suivants
        return scoreDuTour + suivant.scoreCumule();
    }

    @Override
    public String toString() {
        return "Tour " + numero + " - Lancer 1: " + quillesAbattuesLancer1 + ", Lancer 2: " + quillesAbattuesLancer2;
    }
}