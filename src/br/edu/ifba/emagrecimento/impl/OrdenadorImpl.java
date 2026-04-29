package br.edu.ifba.emagrecimento.impl;

import br.edu.ifba.emagrecimento.ordenador.Ordenador;
import br.edu.ifba.emagrecimento.ordenador.TipoOrdenacao;
import java.util.List;

public class OrdenadorImpl extends Ordenador<LeituraMensal> {
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Atribuir valores ou retornar um atributo são operações diretas de memória.
    // Consequência: O sistema pode criar milhares de objetos de indivíduos sem qualquer perda de performance.
   
    public OrdenadorImpl(List<LeituraMensal> leituras, TipoOrdenacao tipoOrdenacao) {
        super(leituras, tipoOrdenacao);
    }

     
    //O(N*logN)
    //Complexidade: O(N * log N) no caso médio, onde N é a quantidade de meses na lista.
    //Justificativa: O método realiza apenas uma verificação de segurança (if) que é $O(1)$ e, em seguida, chama o quicksort. A complexidade do Quicksort domina o método. Ele utiliza a estratégia de "dividir para conquistar", quebrando a lista em partes menores logaritmicamente e comparando os elementos.
    //Consequência: Mesmo que o monitoramento tenha centenas de meses, a resposta será quase instantânea para o usuário no App.java
    
    @Override
    public void ordenar() {
        if(leituras != null && !leituras.isEmpty()){
            quicksort(0, leituras.size() - 1);
        }
    }

   
    //O(N*logN)
    // Complexidade: O(N * log N) no caso médio, onde N é a quantidade de meses na lista.
    //Justificativa: Método auxiliar recursivo que orquestra a divisão do Quicksort.
    //Consequência: Para entradas imensas, pode ocorrer um StackOverflow (estouro de pilha de memória) devido à profundidade excessiva da recursão no pior caso.
    private void quicksort(int inicio, int fim) {
        if (inicio < fim) {
            int pivoIndex = particionar(inicio, fim);

            quicksort(inicio, pivoIndex - 1);
            quicksort(pivoIndex + 1, fim);
        }
    }

    // O(N)
    //Complexidade: O(N) para particionar o sub-array.
    //Justificativa: Há apenas um laço 'for' que itera sobre o intervalo do sub-array da vez.
    //Consequência: Crescimento linear do tempo de iteração com base no tamanho do sub-array.
    private int particionar(int inicio, int fim) {
        LeituraMensal pivo = leituras.get(fim); 
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (tipoOrdenacao == TipoOrdenacao.POR_MASSA_CORPORAL) {
                if (leituras.get(j).getMassaCorporal() <= pivo.getMassaCorporal()) {
                    i++;
                    trocar(i, j);
                }
            } else {
                if (leituras.get(j).getPercentualGordura() <= pivo.getPercentualGordura()) {
                    i++;
                    trocar(i, j);
                }
            }
        }
        trocar(i + 1, fim);

        return i + 1;
    }

    //O(1)
    //Complexidade: O(1)
    //Justificativa: Executa apenas a troca de ponteiros das variáveis na memória, independente do tamanho do array.
    //Consequência: Não gera nenhum impacto perceptível no processamento, mesmo com entradas enormes.
    private void trocar(int i, int j) {
        LeituraMensal temp = leituras.get(i);
        leituras.set(i, leituras.get(j));
        leituras.set(j, temp);
    }
}