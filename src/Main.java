public static void main() {
    Storage<String> storage = new Storage<>();

    storage.add("orange");
    storage.add("apple");
    storage.add("banana");
    storage.add("orange");
    storage.add("grape");

    storage.remove("banana");
    storage.add("pineapple");

    HashMap<String, Integer> stats = storage.statistics();
    System.out.println("Статистика: ");
    for (Map.Entry<String, Integer> entry : stats.entrySet()) {
        System.out.println(entry.getKey() + " - " + entry.getValue());
    }

    System.out.println("История действий: ");
    for (String action : storage.getHistory()) {
        System.out.println(action);
    }
}