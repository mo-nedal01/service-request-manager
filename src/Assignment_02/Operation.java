package Assignment_02;

public class Operation {

    private String operationType;
    private ServiceRequest request;

    public Operation(String operationType, ServiceRequest request) {

        this.operationType = operationType;
        this.request = request;
    }

    public String getOperationType() {
        return operationType;
    }

    public ServiceRequest getRequest() {
        return request;
    }

    @Override
    public String toString() {
        return operationType + ": " + request.getRequestID();
    }
}
