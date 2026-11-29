package ma.emsi.nadahelali;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import java.util.Map;

public class Test3Traducteur {

    public static void main(String[] args) {

        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        // Template avec une variable
        PromptTemplate template1 = PromptTemplate.from(
                "Traduis le texte suivant en anglais : {{it}}");

        Prompt prompt1 = template1.apply("Bonjour, comment vas-tu ?");

        String reponse1 = modele.chat(prompt1.text());
        System.out.println(reponse1);

        // Template avec deux variables
        PromptTemplate template2 = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}");

        Prompt prompt2 = template2.apply(Map.of(
                "langue", "espagnol",
                "texte", "Bonjour, comment vas-tu ?"
        ));

        String reponse2 = modele.chat(prompt2.text());
        System.out.println(reponse2);
    }
}