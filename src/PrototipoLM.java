class PrototipoLM extends CocheDeCarreras {

    private boolean sistemaHibrido;

    public PrototipoLM(String marca, String modelo, int velocidadmax, boolean sistemaHibrido) {
        super(marca, modelo, velocidadmax);
        this.sistemaHibrido = sistemaHibrido;
    }

    @Override
    public void competir() {
        if (sistemaHibrido) {
            System.out.println("El auto usa un sistema híbrido");
        } else {
            System.out.println("El auto no usa un sistema híbrido");
        }
    }
}