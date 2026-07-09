package dio.Kairos.application.input;

import dio.Kairos.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

// Troquei o BigDecimal pelo long para bater com a minha Entidade
public record PersistTransactionInput(@ToolParam(description = "Descrição de gasto") String description,
                                      @ToolParam(description = "Valor do gasto (em centavos)") long amount,
                                      @ToolParam(description = "Categoria de uma Transação") Category category) {
}