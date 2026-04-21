class GranTurismo extends CocheDeCarreras {

    private int pesoExtraLastre;
    public GranTurismo (String marca, String modelo, int velocidadmax,int pesoExtraLastre){
        super(marca,modelo,velocidadmax);
        this.pesoExtraLastre=pesoExtraLastre;
    }

    @Override
    public void competir() {
        System.out.println("El conductor maneja con " + pesoExtraLastre + "kg extra");
    }
}
