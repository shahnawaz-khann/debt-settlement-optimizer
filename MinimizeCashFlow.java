import java.util.*;

public class MinimizeCashFlow {

    static class Person {
        String name;
        long amount;
        Person(String name, long amount) {
            this.name = name;
            this.amount = amount;
        }
    }

    public static List<List<String>> minimizeCashFlow(List<List<String>> transactions) {
        HashMap<String, Long> balance = new HashMap<>();

        // here we are calculating net balance of every person
        for (List<String> t : transactions) {
            String from = t.get(0);
            String to = t.get(1);
            long money = Long.parseLong(t.get(2));
            balance.put(from, balance.getOrDefault(from, 0L) - money);
            balance.put(to, balance.getOrDefault(to, 0L) + money);
        }

        PriorityQueue<Person> payers = new PriorityQueue<>((a, b) -> Long.compare(b.amount, a.amount));
        PriorityQueue<Person> receivers = new PriorityQueue<>((a, b) -> Long.compare(b.amount, a.amount));

        for (String person : balance.keySet()) {
            long amount = balance.get(person);
            if (amount < 0) {
                payers.add(new Person(person, -amount));
            }
            else if (amount > 0) {
                receivers.add(new Person(person, amount));
            }
        }

        List<List<String>> answer = new ArrayList<>();

        while (!payers.isEmpty() && !receivers.isEmpty()) {
            Person payer = payers.poll();
            Person receiver = receivers.poll();
            long settled = Math.min(payer.amount, receiver.amount);
            answer.add(Arrays.asList(payer.name, receiver.name, String.valueOf(settled)));

            payer.amount -= settled;
            receiver.amount -= settled;
            if (payer.amount > 0) {
                payers.add(payer);
            }
            if (receiver.amount > 0) {
                receivers.add(receiver);
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        List<List<String>> transactions = new ArrayList<>();

        transactions.add(Arrays.asList("Tom", "Jerry", "1000"));
        transactions.add(Arrays.asList("Jerry", "Spike", "1000"));
        transactions.add(Arrays.asList("Spike", "Tom", "500"));

        List<List<String>> result = minimizeCashFlow(transactions);

        for (List<String> r : result) {
            System.out.println(r);
        }                           
    }
}