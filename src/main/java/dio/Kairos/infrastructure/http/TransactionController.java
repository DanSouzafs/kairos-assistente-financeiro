package dio.Kairos.infrastructure.http;

import dio.Kairos.application.ListTransactionsByCategoryUseCase;
import dio.Kairos.application.PersistTransactionUseCase;
import dio.Kairos.domain.Category;
import dio.Kairos.infrastructure.http.request.TransactionRequest;
import dio.Kairos.infrastructure.http.response.TransactionResponse;
import org.springframework.ai.audio.tts.TextToSpeechModel; // Import do modelo de fala
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final PersistTransactionUseCase persistTransactionUseCase;
    private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;
    private final TextToSpeechModel textToSpeechModel; // Declarado como final

    // O chatClient construído a partir do chatModel
    private final ChatClient chatClient;

    @Value("classpath:/prompts/system-message.st")
    private Resource systemPrompt;

    // Construtor atualizado recebendo todas as dependências necessárias
    public TransactionController(PersistTransactionUseCase persistTransactionUseCase,
                                 ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase,
                                 GoogleGenAiChatModel chatModel,
                                 TextToSpeechModel textToSpeechModel) {
        this.persistTransactionUseCase = persistTransactionUseCase;
        this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
        this.textToSpeechModel = textToSpeechModel; // Inicializado aqui

        // Mantemos a inicialização do ChatClient
        this.chatClient = ChatClient.builder(chatModel).build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@RequestBody TransactionRequest request) {
        var transaction = persistTransactionUseCase.execute(request.toInput());
        return TransactionResponse.from(transaction);
    }

    @GetMapping("/{category}")
    public List<TransactionResponse> readTransactions(@PathVariable Category category) {
        return listTransactionsByCategoryUseCase.execute(category).stream().map(TransactionResponse::from).toList();
    }

    @PostMapping(value = "/ai", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransactionByVoice(@RequestParam("file") MultipartFile file) {

        var converter = new org.springframework.ai.converter.BeanOutputConverter<>(TransactionRequest.class);

        TransactionRequest requestExtraido = this.chatClient.prompt()
                .system(s -> s.text(systemPrompt)
                        .param("format", converter.getFormat()))
                .user(u -> u.text("Ouça o áudio e extraia os dados da transação.")
                        .media(MimeTypeUtils.parseMimeType(file.getContentType()), file.getResource()))
                .call()
                .entity(converter);

        System.out.println("Objeto extraído pela IA: " + requestExtraido);

        var transaction = persistTransactionUseCase.execute(requestExtraido.toInput());

        return TransactionResponse.from(transaction);
    }
}