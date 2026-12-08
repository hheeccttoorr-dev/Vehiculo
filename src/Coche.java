// Coche es un Vehiculo (hereda de él) y añade el número de puertas
public class Coche extends Vehiculo {
    // Atributo propio de Coche
    private int numeroPuertas;

    // Constructor: super(...) llama al constructor de Vehiculo para guardar la marca,
    // el modelo y el año; después se guarda el número de puertas
    public Coche(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }

    // Sobrescribe mostrarInformacion(): de momento solo llama a la versión de Vehiculo con super
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
    }


    /*
     Si se intenta sobrescribir descripcionCorta() en esta clase, por ejemplo:
     @Override
     public String descripcionCorta() { return "Coche"; }
     el compilador da el error:
     descripcionCorta() in Coche cannot override descripcionCorta() in Vehiculo
     overridden method is final
     Un método final no se puede sobrescribir: impide que las clases hijas
     cambien su comportamiento. Por eso ese intento se borra.
     */
}
