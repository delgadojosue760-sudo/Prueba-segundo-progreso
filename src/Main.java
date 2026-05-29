//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Empleado empleado1=new Empleado("Josue");
        Empleado empleado2=new Empleado("Paula");
        HuellaDigital huella=new HuellaDigital(8);
        ReconocimientoFacial facial=new ReconocimientoFacial(6);
        TokenSeguridad token=new TokenSeguridad(9);

        empleado1.agregarMetodo(huella);
        empleado1.agregarMetodo(token);
        empleado2.agregarMetodo(facial);

        empleado1.mostrarMetodos();
        System.out.println();

        empleado2.mostrarMetodos();
        System.out.println();
        int umbral = 7;
        if(empleado1.tieneMetodoSeguro(umbral)){
            System.out.println(empleado1.getNombre() + "tiene metodo seguro");
        }else{
            System.out.println(empleado1.getNombre()+ "No tiene metodo seguro");
        }
        if(empleado2.tieneMetodoSeguro(umbral)){
            System.out.println(empleado2.getNombre() + "tiene metodo seguro");
        }else{
            System.out.println(empleado2.getNombre()+ "No tiene metodo seguro");
        }
    }
}