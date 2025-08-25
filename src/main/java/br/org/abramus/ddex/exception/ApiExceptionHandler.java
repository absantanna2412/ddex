package br.org.abramus.ddex.exception;

import br.org.abramus.ddex.exception.erros.AbramusBussinesException;
import br.org.abramus.lib.errors.DefaultExceptionHandler;
import br.org.abramus.lib.errors.dtos.ProblemDetail;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.OffsetDateTime;

@ControllerAdvice
public class ApiExceptionHandler extends DefaultExceptionHandler {

    @ExceptionHandler({AbramusBussinesException.class})
    public ResponseEntity<Object> handleAbramusBussinesException(AbramusBussinesException ex, WebRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ProblemDetail erro = ProblemDetail.builder()
                .status(status.value())
                .title(ex.getTitle())
                .detail(ex.getDetail())
                .timestamp(OffsetDateTime.now())
                .instance(ProblemDetail.getInstance(request))
                .build();
        return handleExceptionInternal(ex, erro, new HttpHeaders(), status, request);
    }

}
