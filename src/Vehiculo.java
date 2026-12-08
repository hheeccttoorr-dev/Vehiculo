// Clase padre Vehiculo (Coche y Moto heredan de ella)
public class Vehiculo {
        // Atributos protected: las clases hijas (Coche y Moto) pueden usarlos directamente
        protected String marca;
        protected String modelo;
        protected int anio;

    // Constructor: guarda la marca, el modelo y el año
    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    // Muestra los datos del vehículo por pantalla, uno por línea
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
    }

        // Devuelve la marca y el modelo.
        // Es final: ninguna clase hija puede sobrescribirlo
        public final String descripcionCorta(){
            return marca + " " + modelo;
    }
}
