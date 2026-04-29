package br.edu.ifba.emagrecimento;

import br.edu.ifba.emagrecimento.impl.Individuo;
import br.edu.ifba.emagrecimento.impl.LeituraMensal;
import br.edu.ifba.emagrecimento.impl.OperacoesImpl;
import br.edu.ifba.emagrecimento.impl.SensoriamentoImpl;
import br.edu.ifba.emagrecimento.operacoes.Operacoes;
import br.edu.ifba.emagrecimento.ordenador.TipoOrdenacao;
import br.edu.ifba.emagrecimento.sensoriamento.Sensoriamento;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.TreeMap;

public class App {

    private static final int TOTAL_INDIVIDUOS = 10;
    private static Map<Individuo, List<LeituraMensal>> dadosSistema = new TreeMap<>(); 
    private static Operacoes<Individuo, LeituraMensal> operacoes = new OperacoesImpl();

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE MONITORAMENTO DE PERDA DE PESO COM USO DE MOUNJARO (TIRZEPATIDA) ===");
        System.out.print("Informe a quantidade de meses de monitoramento via sensor (1° Mês  é a base inicial): ");
        int totalMeses = scanner.nextInt();

       
        gerarDadosAtendimento(totalMeses);  
        

        boolean rodando = true;
        
        // implementando (c)
        while(rodando) {
            System.out.println("\n------------- MENU PRINCIPAL -------------");
            System.out.println("1 -  Listar indivíduos em tratamento");
            System.out.println("2 -  Listar leituras dos sensores");
            System.out.println("3 -  Ordenar dados em ordem crescente");
            System.out.println("4 -  Gerar Ranking de Emagrecimento ");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            switch(opcao) {
                case 1:
                    System.out.println("\n--- LISTA DE PACIENTES ---");
                    operacoes.imprimir(new ArrayList<>(dadosSistema.keySet()));
                    break;
                case 2:
                    acessarSubMenuLeituras(scanner);
                    break;
                case 3:
                    System.out.println("\nEscolha o campo para ordenação crescente:");
                    System.out.println("1 - Massa Corporal (Kg)");
                    System.out.println("2 - Percentual de Gordura (%)");
                    int tipo = scanner.nextInt();
                    TipoOrdenacao tipoOrdem = (tipo == 1) ? TipoOrdenacao.POR_MASSA_CORPORAL : TipoOrdenacao.POR_PERCENTUAL_GORDURA;
                    
                    Map<Individuo, List<LeituraMensal>> resultadoOrdenado = operacoes.ordenar(dadosSistema, tipoOrdem);
                    System.out.println("Leituras ordenadas em ordem crescente com sucesso!");
                    System.out.println("--- RESULTADO DA ORDENAÇÃO ---");
                    operacoes.imprimir(resultadoOrdenado);
                    break;
                case 4:
                    operacoes.gerarRankingTaxaEmagrecimento(dadosSistema);
                    break;
                case 0:
                    rodando = false;
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }
   
    //O(N*M)
    //Complexidade:O(N*M) total indivíduos* total de meses 
    //Justificativa: O laço for roda N vezes (total de indivíduos) e dentro dele, o método sensoriamento.gerar(meses) tem complexidade O(meses), resultando em O(N*M) para a geração completa dos dados.
    //Consequência:Se forem monitorados 1 milhão de pacientes por 10 anos, o tempo de inicialização crescerá de forma constante e previsível (linear em relação ao produto dos dois). 
        //O maior gargalo será o consumo de memória RAM para armazenar todos os objetos criados no TreeMap.
    //Explicação do método: Método que cria o paciente (sorteia o sexo e o nome) o coloca no map dadosSistema, associando-o a uma lista de leituras mensais geradas pelo sensoriamento.
    

    // implementando (b)
    private static void gerarDadosAtendimento(int meses) {
        Sensoriamento<LeituraMensal> sensoriamento = new SensoriamentoImpl();
        Random rand = new Random();
        
        char[] sexos = {'M', 'F'};

        for (int i = 1; i <= TOTAL_INDIVIDUOS; i++) {
            int id = i;
            char sexoAleatorio = sexos[rand.nextInt(2)];	
            String nome = Individuo.sortearNome(sexoAleatorio);

            dadosSistema.put(new Individuo(id, nome, sexoAleatorio), sensoriamento.gerar(meses));
        }
        System.out.println(">> Dados puxados automaticamente dos sensores de bioimpedância para os " + TOTAL_INDIVIDUOS + " pacientes.");
    }

   
    private static void acessarSubMenuLeituras(Scanner scanner) {
        System.out.println("\n----- SUBMENU: LEITURAS -----");
        System.out.println("1 - Mostrar de todos os pacientes");
        System.out.println("2 - Mostrar de uma pessoa específica");
        System.out.println("3 - Mostrar apenas homens");
        System.out.println("4 - Mostrar apenas mulheres");
        System.out.print("Escolha uma opção: ");
        int subOpcao = scanner.nextInt();

        Map<Individuo, List<LeituraMensal>> visualizacao = new TreeMap<>();

        switch(subOpcao) {
            case 1:
                operacoes.imprimir(dadosSistema);
                break;
            case 2:
                //O(N)
                //Complexidade:O(N) 
                //Justificativa: O código percorre o keySet do mapa em um laço for. No pior caso, o ID desejado é o último da lista ou não existe, obrigando o sistema a olhar todos os N indivíduos.
                //Consequência:Em uma base de dados maior, uma busca linear O(N) pode causar "travamentos" na interface.
               

                int idDesejadoInt = -1;
                boolean entradaValida = false;
                while (!entradaValida) {
                    System.out.print("Informe o ID da pessoa (Ex: 1): ");
                    String idDesejado = scanner.next();
                    try {
                        idDesejadoInt = Integer.parseInt(idDesejado);
                        entradaValida = true;
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido. Digite apenas números. Tente novamente.");
                    }
                }
                for(Individuo ind : dadosSistema.keySet()) {
                    if(ind.getIdentificacao() == idDesejadoInt) {
                        visualizacao.put(ind, dadosSistema.get(ind));
                        break;
                    }
                }
                if(visualizacao.isEmpty()) {
                    System.out.println("Indivíduo não encontrado.");
                } else {
                    operacoes.imprimir(visualizacao);
                }
                break;
    
            case 3:
               
                //O(N) 
                //Complexidade:O(N) 
                //Justificativa: O algoritmo itera sobre todos os indivíduos N uma única vez para verificar se o atributo sexo corresponde ao filtro e os adiciona em um novo mapa.
                //Consequência:Em uma base de dados maior, uma busca linear O(N) pode causar "travamentos" na interface.
                
                for(Individuo ind : dadosSistema.keySet()) {
                    if(ind.getSexo() == 'M') visualizacao.put(ind, dadosSistema.get(ind));
                }
                operacoes.imprimir(visualizacao);
                break;
            case 4:
                 
                //O(N) 
                //Complexidade:O(N) 
                //Justificativa: O algoritmo itera sobre todos os indivíduos N uma única vez para verificar se o atributo sexo corresponde ao filtro e os adiciona em um novo mapa.
                //Consequência:Em uma base de dados maior, uma busca linear O(N) pode causar "travamentos" na interface.
               
                for(Individuo ind : dadosSistema.keySet()) {
                    if(ind.getSexo() == 'F') visualizacao.put(ind, dadosSistema.get(ind));
                }
                operacoes.imprimir(visualizacao);
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}