package ma.emsi.nadahelali;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

public class Test4Embeddings {

    public static void main(String[] args) {

        EmbeddingModel modele = new BgeSmallEnV15EmbeddingModel();

        String[][] couples = {
                {"Bonjour, comment allez-vous ?", "Salut, quoi de neuf ?"},
                {"Il fait chaud aujourd'hui.", "Il fait froid aujourd'hui."},
                {"Le chat dort sur le canapé.", "La voiture roule vite."},
                {"J'aime le football.", "J'adore jouer au football."},
                {"Paris est la capitale de la France.", "Rabat est la capitale du Maroc."},
                {"Je mange une pomme.", "Je mange une banane."}
        };

        for (String[] couple : couples) {

            String phrase1 = couple[0];
            String phrase2 = couple[1];

            Response<Embedding> reponse1 = modele.embed(phrase1);
            Response<Embedding> reponse2 = modele.embed(phrase2);

            Embedding emb1 = reponse1.content();
            Embedding emb2 = reponse2.content();

            double similarite = CosineSimilarity.between(emb1, emb2);

            System.out.println("Phrase 1 : " + phrase1);
            System.out.println("Phrase 2 : " + phrase2);
            System.out.println("Similarite cosinus : " + similarite);
            System.out.println("-------------------------");
        }
    }
}