public class ReconocimientoFacial extends MetodoAutenticacion{
    public ReconocimientoFacial(int nivelSeguridad){
        super(nivelSeguridad);
    }
    @Override
    public void autenticar(){
        System.out.println("Autenticando Facial");
    }
}
