package ma.emsi.cheradi.tp3cheradi.llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {
    @SystemMessage("""
            Vous etes un guide tourstique qui connait toutes les villes et pays.
            Réponds UNIQUEMENT en JSON, sans Markdown, au format :
            {
              "ville_ou_pays": "...",
              "endroits_a_visiter": ["...", "..."],
              "prix_moyen_repas": "<prix> <devise>"
            }
            """)
    String chat(String prompt);
}