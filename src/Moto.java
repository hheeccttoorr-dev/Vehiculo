// Moto es un Vehiculo (hereda de él) y añade la cilindrada
public class Moto extends Vehiculo{
    // Atributo propio de Moto
    private int cilindrada;

    // Constructor: super(...) llama al constructor de Vehiculo para guardar la marca,
    // el modelo y el año; después se guarda la cilindrada
    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }

    // Sobrescribe mostrarInformacion(): de momento solo llama a la versión de Vehiculo con super
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
    }
}
