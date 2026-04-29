package br.edu.ifba.emagrecimento.operacoes;


import br.edu.ifba.emagrecimento.ordenador.TipoOrdenacao;
import java.util.List;
import java.util.Map;

public interface Operacoes<Monitorado, Leitura> {

    // implementando d.1
    public void imprimir(List<Monitorado> monitorados);

    // implementando d.2
    public void imprimir(Map<Monitorado, List<Leitura>> leituras);

    // implementando d.3
    public Map<Monitorado, List<Leitura>> ordenar(Map<Monitorado, List<Leitura>> leituras, TipoOrdenacao tipoOrdenacao);

    // implementando d.4 (Funcionalidade extra)
    public void gerarRankingTaxaEmagrecimento(Map<Monitorado, List<Leitura>> leituras);
    
}