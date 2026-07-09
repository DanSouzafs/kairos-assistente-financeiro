package dio.Kairos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.FileOutputStream;
import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "ELEVENLABS_API_KEY", matches = ".*")
public class ElevenLabsSpeechModelIT {

    @Autowired
    private TextToSpeechModel speechModel;

    @Test
    void should_produceAudio_when_textIsProvided() throws IOException {

        String textoParaFalar =
                "Olá, Testando algumas coisas. " +
                        "O seu teste de síntese de voz foi um sucesso absoluto. " +
                        "Um dois um dois um dois três.";

        System.out.println("Enviando texto para a ElevenLabs... Aguarde...");

        // ✅ Criamos o prompt com a nova classe
        TextToSpeechPrompt prompt = new TextToSpeechPrompt(textoParaFalar);

        // ✅ Chamamos o modelo com a nova classe
        TextToSpeechResponse response = speechModel.call(prompt);

        // ✅ Extraímos os bytes do áudio (O método continua o mesmo!)
        byte[] audioGerado = response.getResult().getOutput();

        // ✅ Validações
        assertThat(audioGerado).isNotNull();
        assertThat(audioGerado.length).isGreaterThan(0);

        // ✅ Salvando o arquivo
        String caminhoArquivo = "build/teste-acapella-kairos.mp3";
        try (FileOutputStream fos = new FileOutputStream(caminhoArquivo)) {
            fos.write(audioGerado);
        }

        System.out.println("\n========================================");
        System.out.println("🎙️ SUCESSO!");
        System.out.println("🔊 Vá na pasta 'build' e abra: teste-voz-kairos.mp3");
        System.out.println("========================================\n");
    }
}