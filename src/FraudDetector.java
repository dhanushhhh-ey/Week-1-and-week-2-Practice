import java.util.*;

class Transaction {

    int id;
    int amount;

    Transaction(int id, int amount) {
        this.id = id;
        this.amount = amount;
    }
}

class FraudDetector {

    public List<int[]> findTwoSum(List<Transaction> tx, int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        List<int[]> result = new ArrayList<>();

        for (Transaction t : tx) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                result.add(new int[]{
                        map.get(complement).id, t.id
                });
            }

            map.put(t.amount, t);
        }

        return result;
    }
}