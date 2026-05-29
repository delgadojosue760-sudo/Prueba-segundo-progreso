public class TokenSeguridad extends MetodoAutenticacion{
    public TokenSeguridad (int nivelSeguridad){
        super (nivelSeguridad);
    }
    @Override
    public void autenticar(){
        System.out.println("Autenticando token seguridad");
    }
}
