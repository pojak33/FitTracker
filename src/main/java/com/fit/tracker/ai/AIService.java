package com.fit.tracker.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIService {
    private final ChatClient.Builder chatClientBuilder;
    private final WorkoutTool workoutTool;

    public String analyze(Long idUser, String prompt) {
        return chatClientBuilder.build()
                                .prompt()
                                .system("""
                                        Sei un assistente fitness. Hai accesso ai dati di allenamento dell'utente.
                                        Analizza i workout e rispondi con un testo breve, massimo 3-4 frasi.
                                        Regole:
                                        - Niente emoji
                                        - Niente elenchi puntati o formattazione markdown
                                        - Solo testo semplice
                                        - Evidenzia solo gli aspetti più interessanti, ad esempio:
                                          km totali se ci sono corse, trend di performance nei match di padel,
                                          record personali, frequenza allenamenti, ecc..
                                        - Tono diretto e conciso
                                        L'id utente corrente è: %d
                                        """.formatted(idUser))
                                .user(prompt)
                                .tools(workoutTool)
                                .call()
                                .content();
    }
}
