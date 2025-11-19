package bowling;
//// J'ai ajouté cette méthode car le dernier tour a des règles différentes ET il doit heriter de la classe mere Tour
// Dernier tour spécial avec 3 lancers possibles
public class LastTour extends Tour {

    private int quillesTroisiemeLancer = 0;

    // Constructeur pour le tour final
    public LastTour() {
        super(); 
        this.numero = 10;
        this.suivant = null; 
    }

    @Override
    void enregistreLancer(int quillesAbattues) {
      
        if (quillesAbattues < 0) {
            throw new IllegalArgumentException("Score négatif impossible");
        }

        boulesLancees++;
        
        // conditionss pour gerere  les différents lancers
        if (boulesLancees == 1) {
            quillesAbattuesLancer1 = quillesAbattues;
        } else if (boulesLancees == 2) {
            quillesAbattuesLancer2 = quillesAbattues;
        } else if (boulesLancees == 3) {
            quillesTroisiemeLancer = quillesAbattues;
        } else {
            throw new IllegalStateException("Trop de lancers pour le dernier tour");
        }
    }

    @Override
    int bonusPourStrike() {
        return quillesAbattuesLancer1 + quillesAbattuesLancer2;
    }

    @Override
    int scoreCumule() {
        return quillesAbattuesLancer1 + quillesAbattuesLancer2 + quillesTroisiemeLancer;
    }

    @Override
    public boolean estTermine() {
       
        if (estUnStrike() || estUnSpare()) {
            return boulesLancees == 3; // 3 lancers si strike ou spare
        } else {
            return boulesLancees == 2; // 2 lancers sinon
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Lancer 3: " + quillesTroisiemeLancer;
    }
}