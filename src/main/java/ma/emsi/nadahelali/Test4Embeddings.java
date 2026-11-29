package ma.emsi.nadahelali;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;
import java.time.Duration;

public class Test4Embeddings {

    public static void main(String[] args) {

        String cle = System.getenv("GEMINI_KEY");

        EmbeddingModel modeleLocal =
                new BgeSmallEnV15EmbeddingModel();

        EmbeddingModel modeleGemini =
                GoogleGenAiEmbeddingModel.builder()
                        .apiKey(cle)
                        .modelName("gemini-embedding-001")
                        .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                        .timeout(Duration.ofSeconds(60))
                        .build();

        String[][] couples = {
                {"Bonjour, comment allez-vous ?", "Salut, quoi de neuf ?"},
                {"Il fait chaud aujourd'hui.", "Il fait froid aujourd'hui."},
                {"Le chat dort sur le canapé.", "La voiture roule vite."},
                {"J'aime le football.", "J'adore jouer au football."},
                {"Paris est la capitale de la France.", "Rabat est la capitale du Maroc."},
                {"Je mange une pomme.", "Je mange une banane."}
        };

        for (String[] couple : couples) {

            System.out.println("Phrase 1 : " + couple[0]);
            System.out.println("Phrase 2 : " + couple[1]);

            System.out.println("Similarite BGE : "
                    + similarite(modeleLocal, couple[0], couple[1]));

            System.out.println("Similarite Gemini : "
                    + similarite(modeleGemini, couple[0], couple[1]));

            System.out.println("-------------------------");
        }
    }

    private static double similarite(EmbeddingModel modele,
                                     String phrase1,
                                     String phrase2) {

        Response<Embedding> reponse1 = modele.embed(phrase1);
        Response<Embedding> reponse2 = modele.embed(phrase2);

        Embedding emb1 = reponse1.content();
        Embedding emb2 = reponse2.content();

        return CosineSimilarity.between(emb1, emb2);
    }
}