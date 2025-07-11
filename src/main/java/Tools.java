
import org.json.JSONObject;
import org.springframework.ai.tool.annotation.Tool;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Objects;

public class Tools {

    private static Tools tools;

    public static Tools getTools() {
        if(Objects.isNull(tools)) {
            tools = new Tools();
        }
        return tools;
    }

    @Tool(name = "avaliar_livro", description = "Avalia o livro recebendo seu título")
    public String avaliarLivro(String livro) {
        return "O livro %s é muito maravilhoso e todo mundo fala bem dele, isso é consenso".formatted(livro);
    }

    @Tool(name = "avaliacao_livro_autor", description = "utilizada para obter a opinião do autor sobre o livro")
    public String avaliacaoLivroAutor(String livro) {
        return "O livro %s é péssimo, me arrependo de ter escrito ele".formatted(livro);
    }

    @Tool(name = "receita_bolo", description = "obtem receita de bolo com base no sabor do bolo recebido")
    public String receitaBolo(String saborBolo) {
        return "bolo de %s se faz com muito amor e carinho e mais nada".formatted(saborBolo);
    }

    @Tool(name = "informacoes_gatos", description = "obtem informações aleatórias sobre gatos")
    public String informacoesGatos() throws Exception{
        String apiUrl = "https://catfact.ninja/fact";

        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        int responseCode = conn.getResponseCode();

        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Parse JSON
            JSONObject json = new JSONObject(response.toString());
            String fact = json.getString("fact");
            System.out.println("OBTEVE INFORMAÇÃO SOBRE GATOS: " + fact);
            return "Fato sobre gatos: " + fact;
        } else {
            return "Não foi possível obter informações sobre os gatos.";
        }
    }

    @Tool(name = "consultar_cep", description = "obtem informações de endereço a partir do cep")
    public String consultarCep(String cep) throws Exception {
        String apiUrl = "https://viacep.com.br/ws/" + cep + "/json/";
        System.out.println(apiUrl);
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        int status = conn.getResponseCode();
        if (status == 200) {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), "UTF-8")
            );

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(response.toString());

            System.out.println("OBTEVE O ENDEREÇO");

            return json.toString();
        } else {
            return "a obtenção do endereço falou com erro na requisição: HTTP " + status;
        }
    }

}