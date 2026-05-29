public class HuellaDigital extends MetodoAutenticacion{
    public HuellaDigital(int nivelSeguridad){
        super(nivelSeguridad);
    }
    @Override
    public void autenticar(){
        System.out.println("Autenticando la huella");
    }
}
