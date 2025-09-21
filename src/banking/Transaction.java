package banking;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.math.BigDecimal;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Type { DEPOSIT, WITHDRAWAL, TRANSFER }

    private final LocalDateTime timestamp;
    private final Type type;
    private final BigDecimal amount;
    private final String details;

    public Transaction(Type type, BigDecimal amount, String details) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.details = details;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s | %-10s | %10s | %s",
                dtf.format(timestamp),
                type,
                amount.setScale(2, java.math.RoundingMode.HALF_UP).toString(),
                details);
    }
}
