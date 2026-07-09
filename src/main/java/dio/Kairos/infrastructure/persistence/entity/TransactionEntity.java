package dio.Kairos.infrastructure.persistence.entity;

import dio.Kairos.domain.Category;
import dio.Kairos.domain.Transaction;
import dio.Kairos.domain.TransactionId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "transactions")
@EntityListeners(AuditingEntityListener.class) // <-- AUDITORIA AQUI
public class TransactionEntity {

    @Id
    private UUID id;

    private String description;

    private long amount;

    @Enumerated(EnumType.STRING)
    private Category category;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt; // <-- DATA AQUI

    // O método 'from' agora passa a data corretamente
    public static TransactionEntity from(Transaction transaction) {
        return new TransactionEntity(
                transaction.getId().uuid(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getCategory(),
                transaction.getCreatedAt() // Data mapeada
        );
    }

    // O método 'toDomain' agora passa a data corretamente
    public Transaction toDomain() {
        return new Transaction(
                new TransactionId(this.id),
                this.description,
                this.amount,
                this.category,
                this.createdAt // Data mapeada
        );
    }
}