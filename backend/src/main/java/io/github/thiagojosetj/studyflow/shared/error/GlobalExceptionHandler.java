package io.github.thiagojosetj.studyflow.shared.error;

import java.net.URI;
import java.util.Comparator;
import java.util.List;

import io.github.thiagojosetj.studyflow.shared.pagination.InvalidPageRequestException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private static final URI VALIDATION_ERROR = URI.create("urn:studyflow:problem:validation-error");
    private static final URI INVALID_REQUEST = URI.create("urn:studyflow:problem:invalid-request");
    private static final URI INTERNAL_ERROR = URI.create("urn:studyflow:problem:internal-error");

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidation(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        List<FieldErrorResponse> fieldErrors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldErrorResponse(
                        error.getField(),
                        error.getDefaultMessage() == null ? "Invalid value." : error.getDefaultMessage()
                ))
                .sorted(Comparator.comparing(FieldErrorResponse::field))
                .toList();

        ProblemDetail problem = createProblem(
                HttpStatus.BAD_REQUEST,
                VALIDATION_ERROR,
                "Validation failed",
                "One or more fields are invalid.",
                request
        );
        problem.setProperty("fieldErrors", fieldErrors);

        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(InvalidPageRequestException.class)
    public ResponseEntity<ProblemDetail> handleInvalidPageRequest(
            InvalidPageRequestException exception,
            HttpServletRequest request
    ) {
        ProblemDetail problem = createProblem(
                HttpStatus.BAD_REQUEST,
                INVALID_REQUEST,
                "Invalid request",
                exception.getMessage(),
                request
        );
        problem.setProperty(
                "fieldErrors",
                List.of(new FieldErrorResponse(exception.getField(), exception.getMessage()))
        );

        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleUnreadableMessage(
            HttpMessageNotReadableException exception,
            HttpServletRequest request
    ) {
        ProblemDetail problem = createProblem(
                HttpStatus.BAD_REQUEST,
                INVALID_REQUEST,
                "Invalid request",
                "The request body is missing or malformed.",
                request
        );

        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpected(
            Exception exception,
            HttpServletRequest request
    ) {
        if (exception instanceof ErrorResponse errorResponse) {
            return handleFrameworkError(errorResponse, request);
        }

        LOGGER.error("Unexpected error while processing a request.", exception);

        ProblemDetail problem = createProblem(
                HttpStatus.INTERNAL_SERVER_ERROR,
                INTERNAL_ERROR,
                "Internal server error",
                "An unexpected error occurred.",
                request
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problem);
    }

    private ResponseEntity<ProblemDetail> handleFrameworkError(
            ErrorResponse errorResponse,
            HttpServletRequest request
    ) {
        HttpStatusCode status = errorResponse.getStatusCode();
        HttpStatus httpStatus = HttpStatus.resolve(status.value());
        String title = httpStatus == null ? "Request failed" : httpStatus.getReasonPhrase();
        String detail = switch (status.value()) {
            case 400 -> "The request is invalid.";
            case 404 -> "The requested resource was not found.";
            case 405 -> "The HTTP method is not supported for this resource.";
            case 415 -> "The request media type is not supported.";
            default -> "The request could not be processed.";
        };

        ProblemDetail problem = createProblem(
                status,
                URI.create("urn:studyflow:problem:http-" + status.value()),
                title,
                detail,
                request
        );

        return ResponseEntity.status(status)
                .headers(errorResponse.getHeaders())
                .body(problem);
    }

    private ProblemDetail createProblem(
            HttpStatusCode status,
            URI type,
            String title,
            String detail,
            HttpServletRequest request
    ) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setType(type);
        problem.setTitle(title);
        problem.setInstance(URI.create(request.getRequestURI()));
        return problem;
    }
}
