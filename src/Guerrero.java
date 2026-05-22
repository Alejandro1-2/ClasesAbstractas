public class Guerrero extends Personaje {

    public String arma;
    public Integer armadura;

    public Guerrero(String nombre, Double vida, String arma, Integer armadura) {
        super(nombre, vida);
        this.arma     = arma;
        this.armadura = armadura;
    }

    @Override
    public String atacar() {
        return "Golpe brutal con  " + arma;
    }

    @Override
    public Double calcularDaño() {
        return vida * 0.4 + armadura * 2.5;
    }
}
