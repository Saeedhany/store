package com.saeed.store.exception;
import com.saeed.store.dtos.ErrorResponseDto;
import org.slf4j.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.time.LocalDateTime;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 private static final Logger log=LoggerFactory.getLogger(GlobalExceptionHandler.class);
 @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<ErrorResponseDto> notFound(ResourceNotFoundException e){return build(HttpStatus.NOT_FOUND,e.getMessage(),null);}
 @ExceptionHandler({DuplicateResourceException.class,BusinessRuleException.class,RelatedResourceException.class}) public ResponseEntity<ErrorResponseDto> conflict(RuntimeException e){return build(HttpStatus.CONFLICT,e.getMessage(),null);}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<ErrorResponseDto> validation(MethodArgumentNotValidException e){Map<String,String> fields=new LinkedHashMap<>();for(FieldError f:e.getBindingResult().getFieldErrors())fields.put(f.getField(),f.getDefaultMessage());return build(HttpStatus.BAD_REQUEST,"some fields are invalid",fields);}
 @ExceptionHandler(HttpMessageNotReadableException.class) public ResponseEntity<ErrorResponseDto> unreadable(HttpMessageNotReadableException e){return build(HttpStatus.BAD_REQUEST,"request body is not valid JSON",null);}
 @ExceptionHandler(MethodArgumentTypeMismatchException.class) public ResponseEntity<ErrorResponseDto> mismatch(MethodArgumentTypeMismatchException e){return build(HttpStatus.BAD_REQUEST,"invalid value for "+e.getName(),null);}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<ErrorResponseDto> integrity(DataIntegrityViolationException e){return build(HttpStatus.CONFLICT,"cannot delete this resource because it is referenced by another record",null);}
 @ExceptionHandler(RuntimeException.class) public ResponseEntity<ErrorResponseDto> unexpected(RuntimeException e){log.error("Unexpected error",e);return build(HttpStatus.INTERNAL_SERVER_ERROR,"something went wrong on our side",null);}
 private ResponseEntity<ErrorResponseDto> build(HttpStatus s,String m,Map<String,String> f){return ResponseEntity.status(s).body(new ErrorResponseDto(s.value(),s.getReasonPhrase(),m,f,LocalDateTime.now()));}
}