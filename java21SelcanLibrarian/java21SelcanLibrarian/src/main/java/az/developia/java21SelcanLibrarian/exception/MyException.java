package az.developia.java21SelcanLibrarian.exception;

public class MyException extends RuntimeException {
    private int code;
    private String status;
    private String developerMessage;
    private Object data;

    public MyException(String message, int code, String status, String developerMessage, Object data) {
        super(message);
        this.code = code;
        this.status = status;
        this.developerMessage = developerMessage;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public String getStatus() {
        return status;
    }

    public String getDeveloperMessage() {
        return developerMessage;
    }

    public Object getData() {
        return data;
    }
}
