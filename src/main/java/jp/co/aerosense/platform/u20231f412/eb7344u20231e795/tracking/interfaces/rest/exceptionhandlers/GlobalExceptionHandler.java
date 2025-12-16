package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.exceptionhandlers;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.interfaces.rest.resources.MessageResource;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.exceptions.*;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Global exception handler for tracking bounded context.
 * Handles exceptions and provides localized error messages.
 * 
 * @author [Your Name]
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(DroneNotFoundException.class)
    public ResponseEntity<MessageResource> handleDroneNotFoundException(DroneNotFoundException e) {
        String message = messageSource.getMessage(e.getMessage(), null, LocaleContextHolder.getLocale());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new MessageResource(message));
    }

    @ExceptionHandler({ InvalidDroneSerialNumberException.class, InvalidOperationStatusException.class,
            InvalidFlightStateException.class })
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
