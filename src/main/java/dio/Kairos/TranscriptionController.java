package dio.Kairos;

import dio.Kairos.infrastructure.http.response.TransactionResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TranscriptionController {

    private final GoogleGenAiChatModel chatModel;

    // 1. Injetamos o Bean correto do Google
    public TranscriptionController(GoogleGenAiChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @PostMapping(value = "/transcribe", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String transcribe(@RequestParam("file") MultipartFile file) {

        // 2. Criamos o cliente de chat multimodal
        ChatClient chatClient = ChatClient.builder(this.chatModel)
                .defaultSystem("Você é um transcritor de áudio literal. Apenas escreva as palavras exatas que ouvir, sem inventar nada.")
                .build();

        // 3. Enviamos o arquivo que chegou na requisição HTTP direto para a IA
        return chatClient.prompt()
                .user(u -> u.text("Transcreva este áudio.")
                        .media(MimeTypeUtils.parseMimeType(file.getContentType()), file.getResource()))
                .call()
                .content();
    }

}