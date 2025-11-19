package bowling;

/**
 * Cette classe a pour but d'enregistrer le nombre de quilles abattues lors des
 * lancers successifs d'<b>un seul et même</b> joueur, et de calculer le score
 * final de ce joueur
 */
public class PartieMonoJoueur {

    private  Tour premierTour;
    private Tour tourCourant;

    /**
     * Constructeur
     */
    public PartieMonoJoueur() {
        tourCourant = new LastTour();
        for (int numero = 9; numero > 0; numero--) {
            tourCourant = new Tour(numero, tourCourant);
        }
        premierTour = tourCourant;
    }

    /**
     * Cette méthode doit être appelée à chaque lancer de boule
     *
     * @param nombreDeQuillesAbattues le nombre de quilles abattues lors de ce lancer
     * @throws IllegalStateException si la partie est terminée
     * @return vrai si le joueur doit lancer à nouveau pour continuer son tour, faux sinon	
     */
    public boolean enregistreLancer(int nombreDeQuillesAbattues) {
        if (estTerminee()) {
            throw new IllegalStateException("La partie est terminée");
        }

        tourCourant.enregistreLancer(nombreDeQuillesAbattues);
        if (tourCourant.estTermine()) {
            tourCourant = tourCourant.getSuivant();
        }
        return !estTerminee() && tourCourant.getBoulesLancees() > 0;
    }

    /**
     * Cette méthode donne le score du joueur.
     * Si la partie n'est pas terminée, on considère que les lancers restants
     * abattent 0 quille.
     * @return Le score du joueur
     */
    public int score() {
        return premierTour.scoreCumule();
    }

    /**
     * @return vrai si la partie est terminée pour ce joueur, faux sinon
     */
    public boolean estTerminee() {
        return tourCourant == null;
    }

    /**
     * @return Le numéro du tour courant [1..10], ou 0 si le jeu est fini
     */
    public int numeroTourCourant() {
        if (estTerminee()) {
            return 0;
        }
        return tourCourant.getNumero();
    }

    /**
     * @return Le numéro du prochain lancer pour tour courant [1..3], ou 0 si le jeu
     *         est fini
     */
    public int numeroProchainLancer() {
        if (estTerminee()) {
            return 0;
        }
        return tourCourant.getBoulesLancees() + 1;
    }
}