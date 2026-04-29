package br.edu.ifba.emagrecimento.impl;

import br.edu.ifba.emagrecimento.sensoriamento.Sensoriamento;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SensoriamentoImpl implements Sensoriamento<LeituraMensal> {

    //O(N)
    //Complexidade: O(N), onde N é o totalLeituras (meses).
    //Justificativa: Existe apenas um laço de repetição for que itera N vezes para popular a lista.
    //Consequência: Se a entrada de meses for muito grande, o tempo de execução e o consumo de memória aumentarão linearmente. 
    //Explicação: O método gera uma lista de leituras mensais, onde cada leitura é baseada na anterior com variações aleatórias. O número total de leituras é determinado pelo parâmetro totalLeituras, e o processo é linear em relação a esse número.
    // implementando (a)
   public List<LeituraMensal> gerar(int totalLeituras) {
    List<LeituraMensal> leituras = new ArrayList<>();
    Random randomizador = new Random();
    
    // Ponto de partida - 1° MES
    double massa = 80.0 + randomizador.nextDouble() * 40.0; // 80 a 120 kg
    double gordura = 30.0 + randomizador.nextDouble() * 20.0; // 30% a 50%

    for (int i = 0; i < totalLeituras; i++) {
        // Adiciona a leitura do mês atual antes de calcular a variação para o próximo
        leituras.add(new LeituraMensal(massa, gordura));
        
        // --- RANDOM  MASSA CORPORAL ---
        // Perde até 7kg ou ganha até 2kg
        if (randomizador.nextBoolean()) {
            massa -= randomizador.nextDouble() * 7.0; // Perda: 0.0 a 7.0 kg
        } else {
            massa += randomizador.nextDouble() * 2.0; // Ganho: 0.0 a 2.0 kg
        }

        // --- RANDOM  PERCENTUAL DE GORDURA ---
        // Perde até 5% ou ganha até 1%
        if (randomizador.nextBoolean()) {
            gordura -= randomizador.nextDouble() * 5.0; // Perda: 0.0% a 5.0%
        } else {
            gordura += randomizador.nextDouble() * 1.0; // Ganho: 0.0% a 1.0%
        }

        // Travas de segurança para não termos valores negativos ou irreais
        if (massa < 40) massa = 40.0; 
        if (gordura < 3) gordura = 3.0;
    }
    return leituras;
}
}