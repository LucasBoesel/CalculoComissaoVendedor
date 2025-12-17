package br.ulbra.atividade10;

public class Vendedor {
    private String nome;
    private double meta;
    private double totalVendido;

    // Getters
    public String getNome() {
        return nome;
    }

    public double getMeta() {
        return meta;
    }

    public double getTotalVendido() {
        return totalVendido;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMeta(double meta) {
        this.meta = meta;
    }

    public void setTotalVendido(double totalVendido) {
        this.totalVendido = totalVendido;
    }

    // Método para calcular a comissão
    public double calcularComissao() {
        double percentualVendido = (totalVendido / meta) * 100;

        if (percentualVendido < 50) {
            return totalVendido * 0.01; // 1%
        } else if (percentualVendido <= 75) {
            return totalVendido * 0.025; // 2.5%
        } else if (percentualVendido <= 100) {
            return totalVendido * 0.035; // 3.5%
        } else {
            return totalVendido * 0.05; // 5%
        }
    }

    // Método toString
    @Override
    public String toString() {
        return "Vendedor{" +
                "nome = " + nome +
                ", meta = " + meta +
                ", totalVendido = " + totalVendido +
                '}';
    }
}
