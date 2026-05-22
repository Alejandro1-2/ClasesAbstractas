public class Main {

    void main(String[] args) {

        probarPersonajes();
    }

    private static void probarPersonajes() {
        Guerrero guerrero = new Guerrero("Itadori", 120.0, "puro puño limpio", 30);
        Mago     mago = new Mago("Gojo", 80.0, "vacio inifnito purpura", 100.0);

        System.out.println("Nombre: " + guerrero.nombre);
        guerrero.pelea();

        System.out.println("Nombre: " + mago.nombre);
        mago.pelea();
    }
}
