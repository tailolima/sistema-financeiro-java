package service;

import java.util.ArrayList;
import java.util.List;
import model.Gasto;

public class GestorDespesas {
    
    private List<Gasto> listaGastos;

    public GestorDespesas() {
        this.listaGastos = new ArrayList<>();
    }

    public void adicionarGasto(String descricao, double valor) {
        listaGastos.add(new Gasto(descricao, valor));
    }

    public void listarGastos() {
        System.out.println("--- Extrato de Gastos ---");
        for (Gasto g : listaGastos) {
            System.out.println(g);
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (Gasto g : listaGastos) {
            total += g.getValor();
        }
        return total;
    }
}