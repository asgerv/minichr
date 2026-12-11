package dk.asgerv.minichr.domain;

import java.time.LocalDate;
import java.util.Objects;

public record Movement(ChrNumber from, ChrNumber to, int count, LocalDate date) {
    public Movement {
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(date, "date");
        if (count <= 0) {
            throw new IllegalArgumentException("Count must be greater than 0");
        }
        if (from.equals(to)) {
            throw new IllegalArgumentException("A herd cannot move animals to itself");
        }
    }
}