package ma.emsi.cheradi.tp3cheradi.llm;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LlmClient {

    private GuideTouristique guide;

    public LlmClient() {} // constructeur no-arg requis par CDI

    @PostConstruct
    void init() {
        String key = System.getenv("GEMINI_API_KEY");
        if (key == null || key.isBlank()) {
            throw new IllegalStateException("GEMINI_API_KEY non défini");
        }
        ChatModel chatModel = GoogleAiGeminiChatModel.builder()
                .apiKey(key)
                .modelName("gemini-2.5-flash")
                .build();

        this.guide = AiServices.builder(GuideTouristique.class)
                .chatModel(chatModel)
                // (optionnel) mémoire de chat si tu veux
                //.chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .build();
    }

    public String envoyerRequete(String lieu) {
        return guide.chat(lieu);
    }
}
