package br.edu.ifba.emagrecimento.impl;

//implementando (b)
public class LeituraMensal {

    private Double massaCorporal;
    private Double percentualGordura;
    // O(1)
    // Complexidade: Constante.
    // Justificativa: O acesso a um atributo ou a atribuição de um valor é uma operação direta na memória, sem laços ou repetições.
    // Consequência: O tempo de execução é instantâneo, não importa se você tem 10 ou 1 milhão de leituras.
    public LeituraMensal(Double massaCorporal, Double percentualGordura) {
        this.massaCorporal = massaCorporal;
        this.percentualGordura = percentualGordura;
    }

    // O(1)
    // Complexidade: Constante.
    // Justificativa: O acesso a um atributo ou a atribuição de um valor é uma operação direta na memória, sem laços ou repetições.
    // Consequência: O tempo de execução é instantâneo, não importa se você tem 10 ou 1 milhão de leituras.
    public Double getMassaCorporal() {
        return massaCorporal;
    }

    // O(1)
    // Complexidade: Constante.
    // Justificativa: O acesso a um atributo ou a atribuição de um valor é uma operação direta na memória, sem laços ou repetições.
    // Consequência: O tempo de execução é instantâneo, não importa se você tem 10 ou 1 milhão de leituras.
    public void setMassaCorporal(Double massaCorporal) {
        this.massaCorporal = massaCorporal;
    }

    // O(1)
    // Complexidade: Constante.
    // Justificativa: O acesso a um atributo ou a atribuição de um valor é uma operação direta na memória, sem laços ou repetições.
    // Consequência: O tempo de execução é instantâneo, não importa se você tem 10 ou 1 milhão de leituras.
    public Double getPercentualGordura() {
        return percentualGordura;
    }

    // O(1)
    // Complexidade: Constante.
    // Justificativa: O acesso a um atributo ou a atribuição de um valor é uma operação direta na memória, sem laços ou repetições.
    // Consequência: O tempo de execução é instantâneo, não importa se você tem 10 ou 1 milhão de leituras.
    public void setPercentualGordura(Double percentualGordura) {
        this.percentualGordura = percentualGordura;
    }
    
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Ele apenas concatena strings e valores numéricos que já estão prontos.
    // Consequência: Permite uma exibição rápida dos dados no console durante a fase de monitoramento.
    @Override
    public String toString() {
        return String.format("Massa: %.2f kg | Gordura: %.2f%%", massaCorporal, percentualGordura);
    }
}