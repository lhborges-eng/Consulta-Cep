import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Busca {
    public CepAPI buscaend(String cep) {
        URI endereco = URI.create("https://viacep.com.br/ws/"+cep+"/json/");
        HttpRequest request = HttpRequest
                .newBuilder()
                .uri((endereco))
                .build();
        try {
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), CepAPI.class);
        } catch (Exception e) {
            System.out.println("Houve um erro na obtenção de endereço pelo cep...");
            throw new RuntimeException(e);
        }
    }
}
