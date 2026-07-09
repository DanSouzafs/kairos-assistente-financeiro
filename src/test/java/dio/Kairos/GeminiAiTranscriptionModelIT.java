package dio.Kairos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.MimeTypeUtils;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GEMINI_API_KEY", matches = ".*")
public class GeminiAiTranscriptionModelIT {

    @Autowired
    GoogleGenAiChatModel geminiAiChatModelIT;

    @ParameterizedTest
    @CsvSource({
            "Voz1.mp3, mercado",
            "Voz2.mp3, Como Vai",
            "Voz3.mp3, Três",
            "Voz4.mp3, Extraordinário",
            "Voz5.mp3, Céu Cinzento",
            "Voz6.mp3, Ele caminhou até a janela"
    })
    public void should_containExpectedKeywords_when_audioFilesAreProcessed(String fileName, String expectedKeyword) {

        // 1. Criamos o ChatClient e injetamos as regras financeiras que estavam no seu properties
        ChatClient chatClient = ChatClient.builder(geminiAiChatModelIT)
                .defaultSystem("""
                        Áudio em português brasileiro.
                        Áudio tem descrições de gastos financeiros.
                        As frases geralmente contem:
                          - um valor em reais (número + "reais");
                          - uma ação (gastei, paguei, comprei);
                          - um local de estabelecimento(mercado, farmacia, restaurante, loja, etc.).
                        Transcreva o que está sendo dito de forma literal.
                        """)
                .build();

        // 2. Carrega o arquivo de áudio da pasta resources/audio
        var recording = new ClassPathResource("audio/" + fileName);

        // 3. Envia o áudio para o Gemini Multimodal
        String response = chatClient.prompt()
                .user(u -> u.text("Por favor, transcreva este áudio.")
                        .media(MimeTypeUtils.parseMimeType("audio/mp3"), recording))
                .call()
                .content();

        // 4. Imprime bonito no terminal para não perder de vista
        System.out.println("\n========================================");
        System.out.println("🎙️ ARQUIVO: " + fileName);
        System.out.println("🤖 TRANSCRIÇÃO: " + response);
        System.out.println("========================================\n");

        // 5. Valida se a palavra esperada está na resposta (ignorando maiúsculas/minúsculas)
        assertThat(response).containsIgnoringCase(expectedKeyword);
    }
}