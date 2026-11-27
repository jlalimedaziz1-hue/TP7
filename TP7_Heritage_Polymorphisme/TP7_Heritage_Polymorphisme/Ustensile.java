public abstract class Ustensile {
    protected int annee;

    public Ustensile(int annee) {
        this.annee = annee;
    }

    // Valeur commune aux cuillères et aux assiettes rondes
    public double calculerValeur() {
        int age = 2019 - annee;
        if (age < 50) {
            return 0;
        }
        return age - 50;
    }
}
