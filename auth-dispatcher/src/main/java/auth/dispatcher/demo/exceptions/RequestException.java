package auth.dispatcher.demo.exceptions;

import org.springframework.http.HttpStatus;


public class RequestException extends RuntimeException {

    public RequestException(String message) {
        super(message, (Throwable) null);
    }

    public HttpStatus getHttpStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
