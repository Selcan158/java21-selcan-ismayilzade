package az.developia.ecommers_Selcan.response;

public class ContractResponse<T> {
    private String status;
    private String message;
    private T data;

    public ContractResponse() {}

    public ContractResponse(String status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public static <T> ContractResponse<T> success(String message, T data) {
        return new ContractResponse<>("success", message, data);
    }

    public static <T> ContractResponse<T> error(String message) {
        return new ContractResponse<>("error", message, null);
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}
