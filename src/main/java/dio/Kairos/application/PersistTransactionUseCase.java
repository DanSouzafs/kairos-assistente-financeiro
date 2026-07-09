package dio.Kairos.application;

import dio.Kairos.application.input.PersistTransactionInput;
import dio.Kairos.application.output.TransactionOutput;
import dio.Kairos.domain.Transaction;
import dio.Kairos.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {

        // Agora sim! Passamos APENAS a classe de Domínio (Transaction)
        var transaction = transactionRepository.save(
                new Transaction(
                        null,                  // O ID será gerado automaticamente
                        input.description(),
                        input.amount(),
                        input.category(),
                        null                   // A data será carimbada pela nossa nova Auditoria!
                )
        );

        return TransactionOutput.from(transaction);
    }
}