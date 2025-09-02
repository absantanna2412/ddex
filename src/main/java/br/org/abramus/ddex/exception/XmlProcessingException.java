package br.org.abramus.ddex.exception;

/**
 * Exception thrown when there is an error processing XML content
 */
public class XmlProcessingException extends RuntimeException {

    public XmlProcessingException(String message) {
        super(message);
    }

    public XmlProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}