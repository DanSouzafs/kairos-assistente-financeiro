package dio.Kairos.infrastructure.http.request;

import dio.Kairos.application.input.PersistTransactionInput;
import dio.Kairos.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description, amount, category);
    }
}
