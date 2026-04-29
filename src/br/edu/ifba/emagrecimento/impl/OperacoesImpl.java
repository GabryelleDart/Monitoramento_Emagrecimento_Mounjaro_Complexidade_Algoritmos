package br.edu.ifba.emagrecimento.impl;


import br.edu.ifba.emagrecimento.operacoes.Operacoes;
import br.edu.ifba.emagrecimento.ordenador.Ordenador;
import br.edu.ifba.emagrecimento.ordenador.TipoOrdenacao;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class OperacoesImpl implements Operacoes<Individuo, LeituraMensal> {

    // O(N)
    // Complexidade: O(N), sendo N a quantidade de Indivíduos monitorados.
    // Justificativa: Utiliza um único loop for que percorre toda a lista uma vez.
    // Consequência: Se N for grande, a única limitação é o tempo linear de impressão (I/O) no console.
    @Override
    public void imprimir(List<Individuo> monitorados) {
        for (Individuo individuo : monitorados) {
            System.out.println("Indivíduo sendo monitorado: " + individuo);
        }
    }

    // O(N*M)
    // Complexidade: O(N*M), sendo N o total de Indivíduos e M o total de Leituras de cada um.
    // Justificativa: Possui dois laços for aninhados: um para iterar as chaves (Indivíduos) e outro para a lista de valores (Leituras).
    // Consequência: Para uma base de dados muito extensa (ex: milhões de pacientes com milhares de leituras), a complexidade causará demora notável na exibição das informações.
    @Override
    public void imprimir(Map<Individuo, List<LeituraMensal>> leituras) {
        for (Individuo individuo : leituras.keySet()) {
            System.out.println("\nLeituras mensais do(a) paciente " + individuo.getNome() + " [" + individuo.getIdentificacao() + "]:");
            for (LeituraMensal leitura : leituras.get(individuo)) {
                System.out.println("   " + leitura);
            }
        }
    }

    // O(N*(M*logM)
    // Complexidade: O(N*MlogM), sendo N os pacientes e M o tamanho da lista a ser ordenada por paciente.
    // Justificativa: O laço itera sobre N indivíduos, e a cada iteração aciona o Quicksort que tem complexidade M*logM.
    // Consequência: Razoavelmente performático para grandes entradas. Escala bem, a menos que o número de leituras (M) para um único paciente se torne absurdamente colossal.
   @Override
    public Map<Individuo, List<LeituraMensal>> ordenar(Map<Individuo, List<LeituraMensal>> leiturasPorIndividuos,
            TipoOrdenacao tipoOrdenacao) {
        
        // Novo Map para retornar a visualização ordenada
        Map<Individuo, List<LeituraMensal>> leiturasOrdenadas = new TreeMap<>();

        for (Individuo individuo : leiturasPorIndividuos.keySet()) {
            List<LeituraMensal> leiturasOriginais = leiturasPorIndividuos.get(individuo);
            
            // CÓPIA DEFENSIVA MANUAL PARA ORDENAR SEM PERDER A CRONOLOGIA
            List<LeituraMensal> copiaParaOrdenacao = new ArrayList<>();
            for (int i = 0; i < leiturasOriginais.size(); i++) {
                copiaParaOrdenacao.add(leiturasOriginais.get(i));
            }

            // O Quicksort ordena apenas a cópia, preservando a cronologia na lista original
            Ordenador<LeituraMensal> ordenador = new OrdenadorImpl(copiaParaOrdenacao, tipoOrdenacao);
            ordenador.ordenar();

            // Cópia ordenada no mapa de retorno
            leiturasOrdenadas.put(individuo, copiaParaOrdenacao);
        }

        return leiturasOrdenadas;
    }

    // O(N^2)
    // Complexidade: O(N^2), onde N é o total de indivíduos monitorados.
    // Justificativa: Utiliza o algoritmo "Bubble Sort", com dois loops "for" aninhados iterando sobre a mesma lista para classificar o paciente de acordo com a perda de gordura.
    // Consequência: Atende o requisito d.4 do trabalho acadêmico. Como a complexidade é quadrática, se a base de dados fosse gigantesca (Ex: 10 milhões de pessoas), esse código travaria a CPU ("gargalo de processamento"). Para 10 itens, será instantâneo.
    @Override
    public void gerarRankingTaxaEmagrecimento(Map<Individuo, List<LeituraMensal>> leiturasPorIndividuos) {
        List<Individuo> individuos = new ArrayList<>(leiturasPorIndividuos.keySet());
        int n = individuos.size();

        // Bubble Sort - Complexidade O(N²)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                Individuo ind1 = individuos.get(j);
                Individuo ind2 = individuos.get(j + 1);

                double taxa1 = calcularTaxaRelativa(leiturasPorIndividuos.get(ind1));
                double taxa2 = calcularTaxaRelativa(leiturasPorIndividuos.get(ind2));

                // Ordenação Decrescente (Maior taxa primeiro)
                if (taxa1 < taxa2) {
                    Individuo temp = individuos.get(j);
                    individuos.set(j, individuos.get(j + 1));
                    individuos.set(j + 1, temp);
                }
            }
        }

        // Impressão do Resultado
        System.out.println("\n=== RANKING POR TAXA RELATIVA (Perda média por mês) ===");
        for (Individuo ind : individuos) {
            double taxa = calcularTaxaRelativa(leiturasPorIndividuos.get(ind));
            System.out.println(ind.getNome() + " | Taxa: " + String.format("%.2f%% ao mês", taxa));
        }
        
        
    }

    // O(1)
    // Complexidade: Constante.
    // Justificativa: O método acessa diretamente o primeiro e o último elemento da lista através de seus índices (0 e size-1). Não há laços de repetição.
    // Consequência: O cálculo da eficácia do tratamento é instantâneo, independentemente de o paciente ter 12 ou 120 meses de histórico.
    private double calcularTaxaRelativa(List<LeituraMensal> leituras) {
    if (leituras == null || leituras.isEmpty()) return 0;
    
    double inicial = leituras.get(0).getPercentualGordura();
    double finalG = leituras.get(leituras.size() - 1).getPercentualGordura();
    int meses = leituras.size();
    
    // Taxa = (Gordura Inicial - Gordura Final) / Total de Meses
    return (inicial - finalG) / (meses-1);
    }
}