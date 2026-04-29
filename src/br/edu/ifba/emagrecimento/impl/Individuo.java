package br.edu.ifba.emagrecimento.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Individuo implements Comparable<Individuo> {

    private static final List<String> NOMES_HOMENS = new ArrayList<>(Arrays.asList(
        "José", "João", "Antônio", "Francisco", "Luiz", "Paulo", "Carlos", "Manoel", "Pedro", "Marcos",
        "Rafael", "Lucas", "Bruno", "Thiago", "Felipe", "Rodrigo", "Gabriel", "Diego", "Leandro", "Ricardo",
        "Miguel", "Arthur", "Heitor", "Enzo", "Bernardo", "Davi", "Lorenzo", "Theo", "Samuel", "Matheus"
    ));

    private static final List<String> NOMES_MULHERES = new ArrayList<>(Arrays.asList(
        "Maria", "Ana", "Francisca", "Antônia", "Márcia", "Adriana", "Sandra", "Josefa", "Vera", "Patrícia",
        "Juliana", "Camila", "Aline", "Letícia", "Amanda", "Bruna", "Jéssica", "Fernanda", "Gabriela", "Vanessa",
        "Helena", "Alice", "Laura", "Valentina", "Sofia", "Isabela", "Manuela", "Heloísa", "Júlia", "Lívia"
    ));

    private static final Random RANDOM_NOME = new Random();

    private int identificacao = 0;
    private String nome = "";
    private char sexo;
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Atribuir valores ou retornar um atributo são operações diretas de memória.
    // Consequência: O sistema pode criar milhares de objetos de indivíduos sem qualquer perda de performance.
    public Individuo(int identificacao, String nome, char sexo) {
        this.identificacao = identificacao;
        this.nome = nome;
        this.sexo = sexo;
    }
    // O(N)
    // Complexidade: Linear em relação ao número de nomes disponíveis (N) na lista de sorteio.
    // Justificativa: Embora o sorteio do índice seja O(1), o método .remove() em uma ArrayList exige que o Java desloque todos os elementos à direita para preencher o "buraco" deixado pelo nome removido.
    // Consequência: Se a lista de nomes iniciais for gigantesca (ex: 100.000 nomes), o sorteio dos primeiros nomes será ligeiramente mais lento, mas para listas comuns de nomes, a execução é imperceptível.
    public static String sortearNome(char sexo) {
        if (sexo == 'M') {
            return NOMES_HOMENS.remove(RANDOM_NOME.nextInt(NOMES_HOMENS.size()));
        } else {
            return NOMES_MULHERES.remove(RANDOM_NOME.nextInt(NOMES_MULHERES.size()));
        }
    }
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Atribuir valores ou retornar um atributo são operações diretas de memória.
    // Consequência: O sistema pode criar milhares de objetos de indivíduos sem qualquer perda de performance.
    public int getIdentificacao() {
        return identificacao;
    }
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Atribuir valores ou retornar um atributo são operações diretas de memória.
    // Consequência: O sistema pode criar milhares de objetos de indivíduos sem qualquer perda de performance.
    public String getNome() {
        return nome;
    }
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Atribuir valores ou retornar um atributo são operações diretas de memória.
    // Consequência: O sistema pode criar milhares de objetos de indivíduos sem qualquer perda de performance.
    public char getSexo() {
        return sexo;
    }
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Ele apenas junta (concatena) textos e números que já estão na memória.
    // Consequência: A exibição dos dados é instantânea para o usuário, não gerando atrasos no console.
    @Override
    public String toString() {
        return "ID: " + identificacao + " | Nome: " + nome + " | Sexo: " + sexo;
    }
    // O(1)
    // Complexidade: Constante.
    // Justificativa: Realiza apenas uma subtração ou comparação lógica entre dois números (os IDs).
    // Consequência: Como é extremamente rápido, permite que o TreeMap organize os pacientes quase instantaneamente, mesmo em escalas logarítmicas.
    @Override
    public int compareTo(Individuo o) {
        return Integer.compare(this.identificacao, o.getIdentificacao());
    }
}