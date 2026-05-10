package com.bernardoduarte.flyweight;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FlyweightApplicationTests {

	@BeforeEach
	void limparCache() {
		TaxaCambioFactory.limparCache();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void deveReutilizarMesmaTaxaCambioNaFactory() {
		TaxaCambio primeira = TaxaCambioFactory.getTaxaCambio("USD");
		TaxaCambio segunda = TaxaCambioFactory.getTaxaCambio("usd");

		assertSame(primeira, segunda);
		assertEquals(1, TaxaCambioFactory.getTotalTaxas());
	}

	@Test
	void deveRetornarCotacoesFormatadas() {
		GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();
		gerenciador.adicionarTaxa("USD", 5.17);
		gerenciador.adicionarTaxa("EUR", 5.62);
		gerenciador.adicionarTaxa("GBP", 6.55);

		List<String> saida = Arrays.asList(
				"Moeda: USD | Taxa: US$ 5.17",
				"Moeda: EUR | Taxa: EUR 5.62",
				"Moeda: GBP | Taxa: GBP 6.55");

		assertEquals(saida, gerenciador.obterCotacoes());
		assertEquals(3, TaxaCambioFactory.getTotalTaxas());
	}

	@Test
	void deveAtualizarTaxaExistente() {
		GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();
		gerenciador.adicionarTaxa("GBP", 6.55);

		gerenciador.atualizarTaxa("GBP", 6.90);

		assertEquals(Arrays.asList("Moeda: GBP | Taxa: GBP 6.90"), gerenciador.obterCotacoes());
	}

	@Test
	void deveInformarQuandoMoedaNaoExiste() {
		GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();
		ByteArrayOutputStream saida = new ByteArrayOutputStream();
		PrintStream saidaOriginal = System.out;

		try {
			System.setOut(new PrintStream(saida));
			gerenciador.atualizarTaxa("JPY", 1.0);
		} finally {
			System.setOut(saidaOriginal);
		}

		assertEquals("Moeda nao encontrada no gerenciador: JPY", saida.toString().trim());
	}

}