import java.util.*;
import java.util.concurrent.*;

class FlashSaleInventory {

    private ConcurrentHashMap<String, Integer> stock = new ConcurrentHashMap<>();
    private Map<String, Queue<Integer>> waitingList = new ConcurrentHashMap<>();

    public void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
        waitingList.put(productId, new ConcurrentLinkedQueue<>());
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public synchronized String purchaseItem(String productId, int userId) {

        int currentStock = stock.get(productId);

        if (currentStock > 0) {
            stock.put(productId, currentStock - 1);
            return "Success. Remaining: " + (currentStock - 1);
        } else {
            waitingList.get(productId).add(userId);
            return "Added to waiting list. Position: "
                    + waitingList.get(productId).size();
        }
    }
}