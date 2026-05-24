public class Product {

    private String marca;
    private String referencia;
    private int modelo;
    private String placa;
    private String color;
    private double cilindrada;
    public boolean impuestosPagos;

    public Product() {
        this.marca = "YAMAHA";
        this.referencia = "FZ25";
        this.modelo = 2026;
        this.placa = "AB123I";
        this.color = "Azul";
        this.cilindrada = 250.0;
        this.impuestosPagos = true;

    };

    public Product(String marca, String referencia, int modelo, String placa, String color, double cilindrada,
            boolean impuestosPagos) {
        this.marca = marca;
        this.referencia = referencia;
        this.modelo = modelo;
        this.placa = placa;
        this.color = color;
        this.cilindrada = cilindrada;
        this.impuestosPagos = impuestosPagos;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return this.marca;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getReferencia() {
        return this.referencia;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public int getModelo() {
        return this.modelo;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getPlaca() {
        return this.placa;

    }

    public void setColor(String color) {
        this.color = color;
        this.color = color;
    }

    public String getColor() {
        return this.color;
    }

    public void setCilindrada(double cilindrada) {
        this.cilindrada = cilindrada;

    }

    public double getCilindradas() {
        return this.cilindrada;

    }

    public void setImpuestosPagos(boolean impuestosPagos) {
        this.impuestosPagos = impuestosPagos;

    }

    public boolean getImpuestosPagos() {
        return this.impuestosPagos;

    }

    @Override // sobre escritura de metodos
    public String toString() {
        return "Producto[" +
                "marca='" + marca + '\'' +
                ", referencia='" + referencia + '\'' +
                ", modelo=" + modelo +
                ", placa='" + placa + '\'' +
                ", color='" + color + '\'' +
                ", cilindrada=" + cilindrada +
                ", impuestosPagos=" + impuestosPagos +
                ']';

    }

}
