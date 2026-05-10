package com.bernardoduarte.flyweight;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTaxaCambio {

	private final List<Cotacao> cotacoes = new ArrayList<>();

	public void adicionarTaxa(String moeda, double valorEmReais) {
		cotacoes.add(new Cotacao(TaxaCambioFactory.getTaxaCambio(moeda), valorEmReais));
	}

	public void atualizarTaxa(String moeda, double novoValorEmReais) {
		for (int indice = 0; indice < cotacoes.size(); indice++) {
			Cotacao cotacao = cotacoes.get(indice);
			if (cotacao.getMoeda().equalsIgnoreCase(moeda)) {
				cotacoes.set(indice, new Cotacao(TaxaCambioFactory.getTaxaCambio(moeda), novoValorEmReais));
				return;
			}
		}

		System.out.println("Moeda nao encontrada no gerenciador: " + moeda);
	}

	public List<String> obterCotacoes() {
		List<String> saida = new ArrayList<>();
		for (Cotacao cotacao : cotacoes) {
			saida.add(cotacao.obterCotacao());
		}
		return saida;
	}

	public void exibirPainel() {
		System.out.println("=== Gerenciador de Taxa de Cambio (Flyweight) ===");
		for (String cotacao : obterCotacoes()) {
			System.out.println(cotacao);
		}
		System.out.println("===============================================");
	}

}