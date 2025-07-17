package az.developia.java21SelcanLibrarian.exception;

	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.ExceptionHandler;
	import org.springframework.web.bind.annotation.RestControllerAdvice;

	@RestControllerAdvice
	public class GlobalExceptionHandler {

	    @ExceptionHandler(MyException.class)
	    public ResponseEntity<?> handleMyException(MyException ex) {
	        ErrorResponse errorResponse = new ErrorResponse(
	                ex.getMessage(),
	                ex.getStatusCode(),
	                ex.getErrorType(),
	                ex.getDeveloperMessage(),
	                ex.getData()
	        );
	        return new ResponseEntity<>(errorResponse, HttpStatus.valueOf(ex.getStatusCode()));
	    }

	    static class ErrorResponse {
	        private String message;
	        private int statusCode;
	        private String errorType;
	        private String developerMessage;
	        private Object data;

	        public ErrorResponse(String message, int statusCode, String errorType, String developerMessage, Object data) {
	            this.message = message;
	            this.statusCode = statusCode;
	            this.errorType = errorType;
	            this.developerMessage = developerMessage;
	            this.data = data;
	        }

	        // Getters
	        public String getMessage() {
	            return message;
	        }

	        public int getStatusCode() {
	            return statusCode;
	        }

	        public String getErrorType() {
	            return errorType;
	        }

	        public String getDeveloperMessage() {
	            return developerMessage;
	        }

	        public Object getData() {
	            return data;
	        }
	    }
	}
