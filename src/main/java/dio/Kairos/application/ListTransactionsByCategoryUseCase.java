package dio.Kairos.application;

import dio.Kairos.application.output.TransactionOutput;
import dio.Kairos.domain.Category;
import dio.Kairos.domain.TransactionRepository;
import dio.Kairos.infrastructure.http.request.TransactionRequest;
import dio.Kairos.infrastructure.http.response.TransactionResponse;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Service
public class ListTransactionsByCategoryUseCase {
    private final TransactionRepository transactionRepository;

    public ListTransactionsByCategoryUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "List-transactions-by-category", description = "Lista transações financeira por categoria")
    public List<TransactionOutput> execute(@ToolParam(description = "Categoria de uma Transação") Category category) {
        return transactionRepository.findAllByCategory(category).stream().map(TransactionOutput::from).toList();
    }
}
