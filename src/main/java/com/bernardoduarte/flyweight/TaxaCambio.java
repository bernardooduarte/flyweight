package com.bernardoduarte.flyweight;

import java.util.Locale;

public abstract class TaxaCambio {

	private final String moeda;
	private final String simbolo;

	protected TaxaCambio(String moeda, String simbolo) {
		this.moeda = moeda;
		this.simbolo = simbolo;
	}

	public String getMoeda() {
		return moeda;
	}

	public String formatar(double valorEmReais) {
		return simbolo + " " + String.format(Locale.US, "%.2f", valorEmReais);
	}

	public String exibirInfo(double valorEmReais) {
		return "Moeda: " + moeda + " | Taxa: " + formatar(valorEmReais);
	}

}