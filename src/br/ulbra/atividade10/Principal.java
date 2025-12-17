package br.ulbra.atividade10;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        Vendedor vendedor = new Vendedor();

        // Entrada de dados
        System.out.print("Informe o nome do vendedor: ");
        vendedor.setNome(ler.nextLine());

        System.out.print("Informe a meta do vendedor: ");
        vendedor.setMeta(ler.nextDouble());

        System.out.print("Informe o total vendido pelo vendedor: ");
        vendedor.setTotalVendido(ler.nextDouble());

        // Cálculo da comissão
        double comissao = vendedor.calcularComissao();

        // Exibição dos dados
        System.out.println(vendedor);
        System.out.println("Comissão do vendedor: R$ " + comissao);
    }
}
