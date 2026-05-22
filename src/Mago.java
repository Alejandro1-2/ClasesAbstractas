public class Mago extends Personaje {

    public String hechizo;
    public Double mana;

    public Mago(String nombre, Double vida, String hechizo, Double mana) {
        super(nombre, vida);
        this.hechizo = hechizo;
        this.mana    = mana;
    }

    @Override
    public String atacar() {
        return "Lanza super  " + hechizo;
    }

    @Override
    public Double calcularDaño() {
        return mana * 1.8;
    }
}
