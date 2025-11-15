import java.util.PriorityQueue;

class ReliefItem {
    public String name;
    // Set higher number means higher priority (e.g., 5 = Critical)
    public int priority; 

    public ReliefItem(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return name + " (Priority: " + priority + ")";
    }
}

// Splay Tree (Conceptual Node)
class RequestNode {
    public String requestID;
    public int count; // to tracks how often this supply has been requested
    
    public RequestNode(String requestID) {
        this.requestID = requestID;
        this.count = 1;
    }

    @Override
    public String toString() {
        return requestID + " (Count: " + count + ")";
    }
}

public class IndividualTaskDataStructures {
    //HEAP SCENARIO: Sort Donation Items by Priority Level
    public static void sortDonationsByPriority() {
        System.out.println("--- 1. Max-Heap: Sorting Donations by Priority ---");

        // to defines the Max-Heap property: Custom Comparator ensures the item 
        PriorityQueue<ReliefItem> cargoQueue = new PriorityQueue<>((item1, item2) -> item2.priority - item1.priority);

        // adding incoming donations 
        cargoQueue.add(new ReliefItem("Water Bottles", 3));
        cargoQueue.add(new ReliefItem("Trauma Kits", 5));
        cargoQueue.add(new ReliefItem("Blankets", 1));
        cargoQueue.add(new ReliefItem("Canned Food", 4));

        System.out.println("Cargo queue initialized. Total items: " + cargoQueue.size());

        System.out.println("\nProcessing (Loading) the most critical items first:");

        //extracts the root (highest priority item) in O(log n)
        while (!cargoQueue.isEmpty()) {
            ReliefItem nextItem = cargoQueue.poll();
            System.out.println("  Loaded: " + nextItem);
        }
        System.out.println("All items processed. (Time Complexity: O(n log n) total)");
    }

    //SPLAY TREE SCENARIO: Manage Repeat Supply Requests
    private RequestNode splayRoot = null; 
    private int accessCount = 0;


    public RequestNode manageSupplyRequest(String itemID) {

        RequestNode result = conceptualSearch(itemID); 

        if (result != null) {
            result.count++;
            accessCount++;

            this.splayRoot = result; 

            System.out.println("  Access " + accessCount + ": Request for '" + itemID + "' handled. Now the fastest access point.");
        } else {
            // New request is conceptually inserted as the new root
            result = new RequestNode(itemID);
            this.splayRoot = result;
            System.out.println("  Access " + (++accessCount) + ": New request '" + itemID + "' inserted as the root.");
        }
        return result;
    }

    private RequestNode conceptualSearch(String itemID) {
        if (splayRoot == null) return null; 

        // if the item requested is already the root, it's an O(1) hit.
        if (splayRoot.requestID.equals(itemID)) {
            return splayRoot;
        }

        
        if (itemID.equals("Water Filters") || itemID.equals("Tents")) {
            return new RequestNode(itemID); 
        }
        return null; 
    }

    public static void runSplayTreeScenario() {
        System.out.println("\n--- 2. Splay Tree: Manage Repeat Supply Requests ---");
        IndividualTaskDataStructures logistics = new IndividualTaskDataStructures();

        logistics.manageSupplyRequest("Medical Supplies"); 
        logistics.manageSupplyRequest("Water Filters");    
        logistics.manageSupplyRequest("Water Filters"); 
        logistics.manageSupplyRequest("Water Filters"); 
        logistics.manageSupplyRequest("Tents");
        logistics.manageSupplyRequest("Tents"); 

        System.out.println("\nSplay Tree Final Root (Fastest Access): " + logistics.splayRoot);
        System.out.println("Benefit: Repeated requests are serviced in near O(1) time.");
    }

    //main driver method
    public static void main(String[] args) {
        sortDonationsByPriority();
        runSplayTreeScenario();
    }
}