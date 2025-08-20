package config;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class VariaveisDeAmbiente {

  private final Map<String, String> envMap = new HashMap<>();

  public VariaveisDeAmbiente() {
    carregaArquivoEnv();
  }

  private void carregaArquivoEnv() {

    try (BufferedReader reader = new BufferedReader(new FileReader(".env"))) {

      String line;
      while ((line = reader.readLine()) != null) {

        line = line.trim();
        if (line.isEmpty() || line.startsWith("#")) {
          continue;
        }

        String[] parts = line.split("=", 2);
        if (parts.length == 2) {
          String key = parts[0].trim();
          String value = parts[1].trim();

          if (value.startsWith("\"") && value.endsWith("\"")) {
            value = value.substring(1, value.length() - 1);
          }

          envMap.put(key, value);
        }
      }

    } catch (IOException e) {
      System.out.println("\nArquivo .env não encontrado, usando variáveis do sistema.");
    }

  }

  public String get(String key) {
    return envMap.getOrDefault(key, System.getenv(key));
  }

}