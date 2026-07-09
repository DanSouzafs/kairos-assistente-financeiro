package dio.Kairos;

import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TextToSpeechController {

    private final TextToSpeechModel textToSpeechModel;

    // O Spring injeta automaticamente o motor da ElevenLabs que configurei
    public TextToSpeechController(TextToSpeechModel textToSpeechModel) {
        this.textToSpeechModel = textToSpeechModel;
    }

    // O 'produces' diz para o Swagger/Navegador que a resposta é um arquivo de áudio
    @GetMapping(value = "/speak", produces = "audio/mpeg")
    public byte[] speak(@RequestParam("text") String text) {

        System.out.println("Catarina processando o texto: " + text);

        // 1. Monta o prompt com o texto recebido na URL
        TextToSpeechPrompt prompt = new TextToSpeechPrompt(text);

        // 2. Chama a ElevenLabs
        TextToSpeechResponse response = textToSpeechModel.call(prompt);

        // 3. Devolve os bytes do MP3 gerado
        return response.getResult().getOutput();
    }
}