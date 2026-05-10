package com.bernardoduarte.flyweight;

public class Cotacao {

	private final TaxaCambio taxaCambio;
	private final double valorEmReais;

	public Cotacao(TaxaCambio taxaCambio, double valorEmReais) {
		this.taxaCambio = taxaCambio;
		this.valorEmReais = valorEmReais;
	}

	public String getMoeda() {
		return taxaCambio.getMoeda();
	}

	public String obterCotacao() {
		return taxaCambio.exibirInfo(valorEmReais);
	}

	public double getValorEmReais() {
		return valorEmReais;
	}

}