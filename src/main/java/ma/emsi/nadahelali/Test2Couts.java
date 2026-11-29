package ma.emsi.nadahelali;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.output.TokenUsage;

public class Test2Couts {

    public static void main(String[] args) {

        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        UserMessage message = UserMessage.from(
                "Traduis 'bonjour' en anglais");

        ChatResponse reponse = modele.chat(message);

        // Récupérer le texte de la réponse
        String texteReponse = reponse.aiMessage().text();

        // Obtenir le nombre de tokens utilisés
        TokenUsage usage = reponse.tokenUsage();
        int totalTokens = usage.totalTokenCount();
        int inputTokens = usage.inputTokenCount();
        int outputTokens = usage.outputTokenCount();

        System.out.println(texteReponse);
        System.out.println("Tokens en entrée : " + inputTokens);
        System.out.println("Tokens en sortie : " + outputTokens);
        System.out.println("Total des tokens : " + totalTokens);
        double cout = (inputTokens * 0.30
                + outputTokens * 2.50) / 1_000_000;

        long nombreRequetes = (long) (1 / cout);

        System.out.printf("Cout : %.8f USD%n", cout);
        System.out.println("Requetes pour 1 dollar : "
                + nombreRequetes);
    }
}