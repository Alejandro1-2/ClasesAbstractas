public abstract class Personaje {

    public String nombre;
    public Double vida;

    public Personaje(String nombre, Double vida) {
        this.nombre = nombre;
        this.vida   = vida;
    }

    public abstract String atacar();
    public abstract Double calcularDaño();

    public void pelea() {
        System.out.printf("Personaje: %s | Ataque: %s | Daño: %.2f%n",
                getClass().getSimpleName(), atacar(), calcularDaño());
    }
}