public abstract class CocheDeCarreras {
    protected String marca,modelo;
    protected int Velocidadmax;

    public CocheDeCarreras(String marca , String modelo , int Velocidadmax){
        this.marca = marca;
        this.modelo = modelo;
        this.Velocidadmax = Velocidadmax;
    }

    protected CocheDeCarreras() {
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setVelocidadmax(){
        this.Velocidadmax = Velocidadmax;
    }

    public int getVelocidadmax() {
        return Velocidadmax;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getModelo(){
        return modelo;
    }
   public abstract void competir();


  public void mostrarDatos(){
      System.out.println("La Marca del Vehiculo: " + marca);
      System.out.println("El modelo del Vehiculo: " + modelo);
      System.out.println("La velocidad max del vehiculo: " + Velocidadmax);
  }
}
