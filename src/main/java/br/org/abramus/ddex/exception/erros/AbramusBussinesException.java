package br.org.abramus.ddex.exception.erros;

public class AbramusBussinesException extends RuntimeException {
    private final String title;
    private final String detail;

    public AbramusBussinesException(String title, String detail) {
        super(title);
        this.title = title;
        this.detail = detail;
    }

    public String getTitle() {
        return title;
    }

    public String getDetail() {
        return detail;
    }
}
