package ma.emsi.nadahelali;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

public class Test5Rag1 {

    interface Assistant {
        String chat(String message);
    }

    public static void main(String[] args) {

        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        Document document =
                FileSystemDocumentLoader.loadDocument("infos.txt");

        InMemoryEmbeddingStore<TextSegment> embeddingStore =
                new InMemoryEmbeddingStore<>();

        EmbeddingStoreIngestor.ingest(document, embeddingStore);

        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(modele)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(20))
                .contentRetriever(
                        EmbeddingStoreContentRetriever.from(embeddingStore))
                .build();

        String question1 = "Quelle est la capitale de la France ?";
        System.out.println("Question : " + question1);
        System.out.println("Reponse : " + assistant.chat(question1));

        String question2 = "Pierre appelle son chat. Qu'est-ce qu'il pourrait dire ?";
        System.out.println("Question : " + question2);
        System.out.println("Reponse : " + assistant.chat(question2));
    }
}
