package com.acme.pc2.partnership.interfaces.rest.exceptionhandlers;

import com.acme.pc2.partnership.domain.exceptions.*;
import com.acme.pc2.shared.interfaces.rest.resources.MessageResource;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(PartnerAlreadyExistsException.class)
    public ResponseEntity<MessageResource> handlePartnerAlreadyExistsException(PartnerAlreadyExistsException e) {
        String message = messageSource.getMessage(e.getMessage(), null, LocaleContextHolder.getLocale());
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new MessageResource(message));
    }

    @ExceptionHandler({ InvalidEmailAddressException.class, InvalidPhoneNumberException.class,
            InvalidPersonNameException.class })
    public ResponseEntity<MessageResource> handleInvalidValueException(RuntimeException e) {

        String message = resolveMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new MessageResource(message));
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<MessageResource> handleValidationException(ValidationException e) {
        String message = resolveMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new MessageResource(message));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageResource> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        StringBuilder errorMessage = new StringBuilder();
        String prefix = messageSource.getMessage("validation.errors", new Object[] { "" },
                LocaleContextHolder.getLocale());
        errorMessage.append(prefix);

        e.getBindingResult().getFieldErrors().forEach(error -> {
            errorMessage.append(error.getField()).append(" - ").append(error.getDefaultMessage()).append("; ");
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new MessageResource(errorMessage.toString().trim()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageResource> handleGenericException(Exception e) {
        String message = messageSource.getMessage("unexpected.error", new Object[] { e.getMessage() },
                LocaleContextHolder.getLocale());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new MessageResource(message));
    }

    private String resolveMessage(String key) {
        try {

            return messageSource.getMessage(key, null, LocaleContextHolder.getLocale());
        } catch (Exception ex) {

            return key;
        }
    }
}
