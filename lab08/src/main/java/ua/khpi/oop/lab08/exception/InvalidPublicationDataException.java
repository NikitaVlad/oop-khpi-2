package ua.khpi.oop.lab08.exception;

import java.io.IOException;

public class InvalidPublicationDataException extends IOException {
    public InvalidPublicationDataException(String message) {
        super(message);
    }
    public InvalidPublicationDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
