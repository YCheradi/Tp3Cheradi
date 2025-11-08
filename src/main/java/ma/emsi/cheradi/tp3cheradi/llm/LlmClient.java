package ma.emsi.cheradi.tp3cheradi.llm;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;

public class LlmClient {
    private final String key;
    private final GuideTouristique guideTouristique;

    public LlmClient() {
        this.key = System.getenv("GEMINI_API_KEY");
        if (key == null || key.isBlank()) {
            throw new RuntimeException("GEMINI_API_KEY environment variable has not been set");
        }
        ChatModel chatModel = GoogleAiGeminiChatModel.builder()
                .apiKey(key)
                .modelName("gemini-2.5-flash")
                .build();

        this.guideTouristique = AiServices.builder(GuideTouristique.class)
                .chatModel(chatModel)
                .build();
    }

    public String envoyerRequete(String lieu) {
        return envoyerRequete(lieu, 2);
    }

    public String envoyerRequete(String lieu, int nb) {
        String prompt = """
                Donne uniquement un JSON valide pour %s avec exactement %d endroits à visiter.
                N'utilise pas Markdown.
                """.formatted(lieu, nb);
        return guideTouristique.chat(prompt);
    }
}