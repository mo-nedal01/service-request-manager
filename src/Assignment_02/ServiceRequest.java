package Assignment_02;

public class ServiceRequest {

    private int requestID;
    private String studentName;
    private String serviceType;
    private int priority;
    private String description;

    public ServiceRequest(int requestID, String studentName,String serviceType, int priority, String description) {

        this.requestID = requestID;
        this.studentName = studentName;
        this.serviceType = serviceType;
        this.priority = priority;
        this.description = description;
    }

    public int getRequestID() {
        return requestID;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public void setRequestID(int requestID) {
        this.requestID = requestID;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object obj) {

        if (obj instanceof ServiceRequest) {
            ServiceRequest request = (ServiceRequest) obj;
            return this.requestID == request.getRequestID();
        }
        return false;
    }

    @Override
    public int hashCode() {
        return requestID;
    }

    @Override
    public String toString() {
        return "Request ID: " + requestID
                + "\nStudent Name: " + studentName
                + "\nService Type: " + serviceType
                + "\nPriority: " + priority
                + "\nDescription: " + description;
    }
}
