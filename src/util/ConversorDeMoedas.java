package util;

import api.ExchangeRate;
import api.Response;
import com.google.gson.Gson;

import java.util.Map;

public class ConversorDeMoedas {

  public double convert(String baseCurrency, String targetCurrency, double amount) {

    ExchangeRate connector = new ExchangeRate();
    String jsonResponse = connector.fetchExchangeRates("USD");

    Gson gson = new Gson();
    Response response = gson.fromJson(jsonResponse, Response.class);
    Map<String, Double> rates = response.conversionRates();

    if (rates == null) {
      throw new RuntimeException("Não foi possível obter as taxas de conversão.");
    }

    Double baseRate = rates.get(baseCurrency.toUpperCase());
    if (baseRate == null) {
      throw new IllegalArgumentException("Moeda de origem '" + baseCurrency + "' não encontrada.");
    }

    Double targetRate = rates.get(targetCurrency.toUpperCase());
    if (targetRate == null) {
      throw new IllegalArgumentException("Moeda de destino '" + targetCurrency + "' não encontrada.");
    }

    return (amount / baseRate) * targetRate;

  }

}