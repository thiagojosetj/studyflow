package io.github.thiagojosetj.studyflow.shared.pagination;

public class InvalidPageRequestException extends IllegalArgumentException {

    private final String field;

    public InvalidPageRequestException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}

