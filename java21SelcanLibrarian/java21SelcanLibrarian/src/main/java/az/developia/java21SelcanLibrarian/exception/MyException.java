package az.developia.java21SelcanLibrarian.exception;

	public class MyException extends RuntimeException {
	    private int statusCode;
	    private String errorType;
	    private String developerMessage;
	    private Object data;

	    public MyException(String message, int statusCode, String errorType, String developerMessage, Object data) {
	        super(message);
	        this.statusCode = statusCode;
	        this.errorType = errorType;
	        this.developerMessage = developerMessage;
	        this.data = data;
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
