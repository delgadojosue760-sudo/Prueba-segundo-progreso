import java.util.ArrayList;
public class Empleado {
    private String nombre;
    private ArrayList<MetodoAutenticacion> metodos;
    public Empleado(String nombre) {
        this.nombre= nombre;
        metodos = new ArrayList<>();
    }

    public void agregarMetodo(MetodoAutenticacion metodo){
        metodos.add(metodo);
    }
    public void mostrarMetodos(){
        System.out.println("Empleado " + nombre);
        for (MetodoAutenticacion metodo : metodos){
            metodo.autenticar();
            System.out.println("Nivel Seguridad"+ metodo.getNivelseguridad());
        }
    }

    public void verificarSeguridad(int umbral){
        boolean encontrado  = false;
        for(MetodoAutenticacion metodo: metodos){
           if (metodo.getNivelseguridad() > umbral){
               encontrado = true;
           }
        }
        if (encontrado){
            System.out.println(nombre + "tiene metodo seguro");
        } else { System.out.println(nombre + "no tiene metodo seguro");
        }
    }

    public boolean tieneMetodoSeguro(int umbral) {
        for (MetodoAutenticacion metodo : metodos) {
            if (metodo.getNivelSeguridad() > umbral) {
                return true;
            }
        }

        return false;
    }
    public String getNombre(){
        return nombre;
    }
}
