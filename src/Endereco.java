public class Endereco {
    private String rua, numero, cidade, estado;

    public Endereco(String rua, String numero, String cidade, String estado) {
        this.rua = rua;
        this.numero = numero;
        this.cidade = cidade;
        this.estado = estado;
    }

    public String getRua() {
        return rua;
    }

    public String getNumero() {
        return numero;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "\nRua: " + rua + "\nNúmero: " + numero +
               "\nCidade: " + cidade + "\nEstado: " + estado;
    }
}