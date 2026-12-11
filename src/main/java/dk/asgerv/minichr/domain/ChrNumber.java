package dk.asgerv.minichr.domain;

public record ChrNumber(String value) {
    public ChrNumber {
        if (value == null || !value.matches("\\d+")) {
            throw new IllegalArgumentException("Invalid CHR number: " + value);
        }
    }
}
