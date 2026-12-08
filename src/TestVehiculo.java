// Clase de prueba
public class TestVehiculo {
    // Método main: aquí empieza el programa. Está escrito sin String[] args,
    // algo que solo admiten las versiones recientes de Java (a partir de la 25).
    static void main() {
        // Creamos un coche y una moto
        Coche coche = new Coche("BMW" ,"M4", 2026, 3);
        Moto moto = new Moto ("BMW", "S1000RR", 2025, 999);

        // Mostramos los datos del coche y su descripción corta, separando con guiones
        coche.mostrarInformacion();
        System.out.println("--------------");
        System.out.println(coche.descripcionCorta());
        System.out.println("--------------");
        // Hacemos lo mismo con la moto
        moto.mostrarInformacion();
        System.out.println("--------------");
        System.out.println(moto.descripcionCorta());
        System.out.println("--------------");



    }
}
