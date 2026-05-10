package com.bernardoduarte.flyweight;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class TaxaCambioFactory {

	private static final Map<String, TaxaCambio> taxas = new HashMap<>();

	private TaxaCambioFactory() {
	}

	public static TaxaCambio getTaxaCambio(String moeda) {
		String chave = moeda.toUpperCase(Locale.ROOT);
		TaxaCambio taxa = taxas.get(chave);

		if (taxa == null) {
			taxa = criarTaxaCambio(chave);
			taxas.put(chave, taxa);
		}

		return taxa;
	}

	public static int getTotalTaxas() {
		return taxas.size();
	}

	static void limparCache() {
		taxas.clear();
	}

	private static TaxaCambio criarTaxaCambio(String moeda) {
		return switch (moeda) {
			case "USD" -> new DolarAmericano();
			case "EUR" -> new Euro();
			case "GBP" -> new LibraEsterlina();
			default -> throw new IllegalArgumentException("Moeda nao suportada: " + moeda);
		};
	}

}