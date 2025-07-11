import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.support.ToolCallbacks;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OpenAiChatOptions chatOptions = OpenAiChatOptions.builder()
                                                            .model(OpenAiApi.ChatModel.GPT_4_O_MINI)
                                                            .build();

        OpenAiApi api = OpenAiApi.builder()
                                    .apiKey(System.getenv("OPENAI_API_KEY"))
                                    .build();

        OpenAiChatModel model = OpenAiChatModel.builder()
                                                .openAiApi(api)
                                                .defaultOptions(chatOptions)
                                                .build();

        ChatClient chatClient = ChatClient.builder(model)
                                            .defaultToolCallbacks(ToolCallbacks.from(Tools.getTools()))
                                            .build();

        Scanner sc = new Scanner(System.in);
        Prompt prompt = Prompt.builder().messages(List.of(
                new SystemMessage("Responda apenas com base no que lhe for informado nas mensagens e retornos de tools e functions, " +
                        "caso não haja contexto suficiente para responder continue buscando, " +
                        "caso veja que não tem mais jeito, apenas diga que não consegue responder o prompt caso não haja informação suficiente no contexto que lhe foi passado. " +
                        "pode chamar as functions várias vezes caso o contexto ainda nao atenda 100% ao prompt"),
                new UserMessage(sc.nextLine())
        )).build();

        System.out.println(chatClient.prompt(prompt).call().content());
    }
}