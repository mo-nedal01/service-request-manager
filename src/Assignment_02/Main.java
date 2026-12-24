package Assignment_02;

import java.util.Scanner;

public class Main {

    static Scanner in = new Scanner(System.in);

    static final int Capacity = 100;

    static Stack<Operation> operations = new Stack<>();

    static SimpleQueue<ServiceRequest> normalRequests = new SimpleQueue<>();

    static PriorityQueue<ServiceRequest> priorityRequests = new PriorityQueue<>();

    static Deque<ServiceRequest> dequeRequests = new Deque<>();

    static int processedNormalRequests = 0;
    static int processedPriorityRequests = 0;

    public static void main(String[] args) {

        boolean userSelect = true;

        while (userSelect) {
            displayMenu();

            int userselectlist = readInt("Choose: ");
            switch (userselectlist) {
                case 1:
                    addNormalRequest();
                    break;

                case 2:
                    processNormalRequest();
                    break;

                case 3:
                    displayNormalRequests();
                    break;

                case 4:
                    addPriorityRequest();
                    break;

                case 5:
                    processPriorityRequest();
                    break;

                case 6:
                    manageDeque();
                    break;

                case 7:
                    undoLastOperation();
                    break;

                case 8:
                    displayLastOperation();
                    break;

                case 9:
                    displayStatistics();
                    break;

                case 10:
                    searchRequest();
                    break;

                case 11:
                    displayNextPriorityRequest();
                    break;

                case 0:
                    userSelect = false;
                    System.out.println("Goodbye ...");
                    break;

                default:
                    System.out.println("Invalid Choice ...");
            }
        }

        in.close();
    }

    // Main Menu
    public static void displayMenu() {

        System.out.println("\n======= CAMPUS SERVICE CENTER =======");

        System.out.println("1. Add New Normal Request");
        System.out.println("2. Process Normal Request");
        System.out.println("3. Display Normal Requests");
        System.out.println("4. Add Priority Request");
        System.out.println("5. Process Priority Request");
        System.out.println("6. Manage Deque");
        System.out.println("7. Undo Last Operation");
        System.out.println("8. Display Last Operation");
        System.out.println("9. Display System Statistics");
        System.out.println("10. Search Request by ID");
        System.out.println("11. Display Next Priority Request");
        System.out.println("0. Exit");
    }

    // Create Service Request
    public static ServiceRequest createRequest(int priority) {

        int requestID;

        while (true) {

            requestID = readRequestID();

            if (!isDuplicateID(requestID)) {
                break;
            }

            System.out.println("Request ID Already Exists ...");
        }

        String studentName = readRequiredText(
                "Enter Student Name: ");

        String serviceType = readRequiredText(
                "Enter Service Type: ");

        String description = readRequiredText(
                "Enter Description: ");

        return new ServiceRequest(
                requestID,
                studentName,
                serviceType,
                priority,
                description
        );
    }

    // Simple Queue Operations
    public static void addNormalRequest() {

        System.out.println("\n----- Add Normal Request -----");

        if (isFull(normalRequests.size())) {

            System.out.println("Normal Queue Is Full ...");
            return;
        }

        ServiceRequest request = createRequest(3);

        normalRequests.enqueue(request);

        operations.push(new Operation(
                "Add Normal Request", request));

        System.out.println("Request Added Successfully ...");
    }

    public static void processNormalRequest() {

        System.out.println("\n----- Process Normal Request -----");

        ServiceRequest request = normalRequests.dequeue();

        if (request != null) {

            processedNormalRequests++;

            System.out.println("Processed Request:");
            System.out.println(request);

            operations.push(new Operation(
                    "Process Normal Request", request));
        }
    }

    public static void displayNormalRequests() {

        System.out.println("\n----- Normal Requests -----");

        normalRequests.display();

        System.out.println("Waiting Requests: "
                + normalRequests.size());

        if (!normalRequests.isEmpty()) {

            System.out.println("\nNext Request:");
            System.out.println(normalRequests.peek());
        }
    }

    // Priority Queue Operations
    public static void addPriorityRequest() {

        System.out.println("\n----- Add Priority Request -----");

        if (isFull(priorityRequests.size())) {

            System.out.println("Priority Queue Is Full ...");
            return;
        }

        int priority = readPriority();

        ServiceRequest request = createRequest(priority);

        priorityRequests.add(request, request.getPriority());

        operations.push(new Operation("Add Priority Request", request));

        System.out.println("Priority Request Added Successfully ...");

        System.out.println("\nNext Priority Request:");

        System.out.println(priorityRequests.peek());
    }

    public static void processPriorityRequest() {

        System.out.println("\n----- Process Priority Request -----");

        ServiceRequest request = priorityRequests.poll();

        if (request != null) {

            processedPriorityRequests++;

            System.out.println("Processed Priority Request:");
            System.out.println(request);

            operations.push(new Operation("Process Priority Request", request));
        }
    }

    public static void displayNextPriorityRequest() {

        System.out.println("\n----- Next Priority Request -----");

        ServiceRequest request = priorityRequests.peek();

        if (request != null) {
            System.out.println(request);
        }
    }

    // Deque Menu
    public static void displayDequeMenu() {

        System.out.println("\n======= DEQUE MANAGEMENT =======");

        System.out.println("1. Add Request at Front");
        System.out.println("2. Add Request at Rear");
        System.out.println("3. Remove Request from Front");
        System.out.println("4. Remove Request from Rear");
        System.out.println("5. Display First Request");
        System.out.println("6. Display Last Request");
        System.out.println("7. Display All Deque Requests");
        System.out.println("8. Display Deque Size");
        System.out.println("0. Back to Main Menu");
    }

    public static void manageDeque() {

        boolean userSelect = true;

        while (userSelect) {

            displayDequeMenu();

            int userselectlist = readInt("Choose: ");

            switch (userselectlist) {

                case 1:
                    addDequeFront();
                    break;

                case 2:
                    addDequeRear();
                    break;

                case 3:
                    removeDequeFront();
                    break;

                case 4:
                    removeDequeRear();
                    break;

                case 5:
                    displayDequeFirst();
                    break;

                case 6:
                    displayDequeLast();
                    break;

                case 7:
                    dequeRequests.display();
                    break;

                case 8:
                    System.out.println("Deque Size: "
                            + dequeRequests.size());
                    break;

                case 0:
                    userSelect = false;
                    break;

                default:
                    System.out.println("Invalid Choice ...");
            }
        }
    }

    // Deque Operations
    public static void addDequeFront() {

        System.out.println("\n----- Add Request at Front -----");

        if (isFull(dequeRequests.size())) {
            System.out.println("Deque Is Full ...");
            return;
        }

        ServiceRequest request = createRequest(3);
        dequeRequests.addFirst(request);
        operations.push(new Operation("Add Deque Front", request));

        System.out.println("Request Added at Front Successfully ...");
    }

    public static void addDequeRear() {
        System.out.println("\n----- Add Request at Rear -----");

        if (isFull(dequeRequests.size())) {
            System.out.println("Deque Is Full ...");
            return;
        }

        ServiceRequest request = createRequest(3);
        dequeRequests.addLast(request);
        operations.push(new Operation("Add Deque Rear", request));
        System.out.println("Request Added at Rear Successfully ...");
    }

    public static void removeDequeFront() {
        System.out.println("\n----- Remove Request from Front -----");

        ServiceRequest request = dequeRequests.removeFirst();

        if (request != null) {

            System.out.println("Removed Request:");
            System.out.println(request);

            operations.push(new Operation("Remove Deque Front", request));
        }
    }

    public static void removeDequeRear() {
        System.out.println("\n----- Remove Request from Rear -----");
        ServiceRequest request = dequeRequests.removeLast();

        if (request != null) {
            System.out.println("Removed Request:");
            System.out.println(request);

            operations.push(new Operation("Remove Deque Rear", request));
        }
    }

    public static void displayDequeFirst() {
        System.out.println("\n----- First Request -----");
        ServiceRequest request = dequeRequests.peekFirst();

        if (request != null) {
            System.out.println(request);
        }
    }

    public static void displayDequeLast() {
        System.out.println("\n----- Last Request -----");
        ServiceRequest request = dequeRequests.peekLast();

        if (request != null) {
            System.out.println(request);
        }
    }

    // Stack and Undo Operations
    public static void undoLastOperation() {
        System.out.println("\n----- Undo Last Operation -----");

        if (operations.isEmpty()) {
            System.out.println("No Operations to Undo ...");
            return;
        }

        Operation operation = operations.peek();
        String operationType = operation.getOperationType();
        ServiceRequest request = operation.getRequest();

        switch (operationType) {

            case "Add Normal Request":
                if (normalRequests.removeLast() == null) {
                    return;
                }
                break;

            case "Process Normal Request":
                normalRequests.addFirst(request);
                processedNormalRequests--;
                break;

            case "Add Priority Request":
                if (!priorityRequests.remove(request)) {
                    return;
                }
                break;

            case "Process Priority Request":

                priorityRequests.restoreFirst(request, request.getPriority());
                processedPriorityRequests--;
                break;

            case "Add Deque Front":
                if (dequeRequests.removeFirst() == null) {
                    return;
                }
                break;

            case "Add Deque Rear":
                if (dequeRequests.removeLast() == null) {
                    return;
                }
                break;

            case "Remove Deque Front":
                dequeRequests.addFirst(request);
                break;

            case "Remove Deque Rear":
                dequeRequests.addLast(request);
                break;

            default:
                System.out.println("Unknown Operation ...");
                return;
        }

        operations.pop();
        System.out.println("Operation Undone Successfully ...");
        System.out.println("Undone Operation: " + operation);
    }

    public static void displayLastOperation() {
        System.out.println("\n----- Last Operation -----");
        Operation operation = operations.peek();

        if (operation != null) {
            System.out.println(operation);
        }
    }

    // Search Operations
    public static void searchRequest() {
        System.out.println("\n----- Search Request -----");
        int requestID = readRequestID();
        String location = getRequestLocation(requestID);

        if (location != null) {
            System.out.println("Request Found ...");
            System.out.println("Request ID: " + requestID);
            System.out.println("Location: " + location);
        } else {
            System.out.println("Request Not Found ...");
        }
    }

    public static String getRequestLocation(int requestID) {
        ServiceRequest request = new ServiceRequest(requestID, "", "", 3, "");

        if (normalRequests.search(request)) {
            return "Normal Queue";
        }

        if (priorityRequests.search(request)) {
            return "Priority Queue";
        }

        if (dequeRequests.search(request)) {
            return "Deque";
        }
        return null;
    }

    // Input Validation
    public static boolean isDuplicateID(int requestID) {
        return getRequestLocation(requestID) != null;
    }

    public static boolean isFull(int size) {
        return size >= Capacity;
    }

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(
                        in.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Invalid Input ... Enter a Number.");
            }
        }
    }

    public static int readRequestID() {
        while (true) {
            int requestID = readInt("Enter Request ID: ");

            if (requestID > 0) {
                return requestID;
            }
            System.out.println("Invalid Request ID ...");
        }
    }

    public static String readRequiredText(String message) {

        while (true) {

            System.out.print(message);
            String text = in.nextLine().trim();

            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Field Cannot Be Empty ...");
        }
    }

    public static int readPriority() {

        System.out.println("1. High Priority");
        System.out.println("2. Medium Priority");
        System.out.println("3. Low Priority");

        while (true) {

            int priority = readInt("Enter Priority: ");

            if (priority >= 1 && priority <= 3) {
                return priority;
            }
            System.out.println("Invalid Priority ...");
        }
    }

    // System Statistics
    public static void displayStatistics() {

        System.out.println("\n======= SYSTEM STATISTICS =======");

        System.out.println("Normal Waiting Requests: " + normalRequests.size());

        System.out.println("Priority Waiting Requests: " + priorityRequests.size());

        System.out.println("Deque Requests: " + dequeRequests.size());

        int totalWaiting = normalRequests.size()
                + priorityRequests.size()
                + dequeRequests.size();

        System.out.println("Total Waiting Requests: " + totalWaiting);

        System.out.println("---------------------------------");

        System.out.println("Processed Normal Requests: " + processedNormalRequests);

        System.out.println("Processed Priority Requests: " + processedPriorityRequests);

        int totalProcessed = processedNormalRequests + processedPriorityRequests;

        System.out.println("Total Processed Requests: " + totalProcessed);

        System.out.println("---------------------------------");

        System.out.println("Recorded Operations: " + operations.size());

        System.out.println("Maximum Capacity per Queue: " + Capacity);

        System.out.println("=================================");
    }

}
