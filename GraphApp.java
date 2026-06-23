import java.util.*;

public class GraphApp {

    Map<String, List<String>> graph = new HashMap<>();

    // Add user
    void addUser(String user) {
        graph.putIfAbsent(user, new ArrayList<>());
    }

    // Add connection
    void addConnection(String u1, String u2) {
        if (!graph.containsKey(u1) || !graph.containsKey(u2)) {
            System.out.println("User not found");
            return;
        }
        graph.get(u1).add(u2);
        graph.get(u2).add(u1);
    }
    void showFriends(String user) {
    if (!graph.containsKey(user)) {
        System.out.println("User not found");
        return;
    }
    System.out.println("Friends of " + user + ": " + graph.get(user));
}
List<String> shortestPath(String start, String end) {
    Queue<String> queue = new LinkedList<>();
    Map<String, String> parent = new HashMap<>();
    Set<String> visited = new HashSet<>();

    queue.add(start);
    visited.add(start);

    while (!queue.isEmpty()) {
        String current = queue.poll();

        if (current.equals(end)) {
            break;
        }

        for (String neighbor : graph.get(current)) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor);
                parent.put(neighbor, current);
                queue.add(neighbor);
            }
        }
    }

    // Reconstruct path
    List<String> path = new ArrayList<>();
    String step = end;

    while (step != null) {
        path.add(0, step);
        step = parent.get(step);
    }

    if (!path.get(0).equals(start)) {
        return new ArrayList<>(); // no path
    }

    return path;
}
void dfs(String node, Set<String> visited, List<String> component) {
        visited.add(node);
        component.add(node);

        for (String neighbor : graph.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, component);
            }
        }
    }

    // Find connected components
    void findConnectedComponents() {
        Set<String> visited = new HashSet<>();

        for (String node : graph.keySet()) {
            if (!visited.contains(node)) {
                List<String> component = new ArrayList<>();
                dfs(node, visited, component);
                System.out.println(component);
            }
        }
    }
    // Menu system
    void menu() {
    Scanner sc = new Scanner(System.in);

    while (true) {

        System.out.println("\n1. Add User");
        System.out.println("2. Add Connection");
        System.out.println("3. Show Graph");
        System.out.println("4. Show Friends");
        System.out.println("5. Shortest Path");
        System.out.println("6. Connected Components");
            System.out.println("7. Exit");

        

        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter user: ");
            String user = sc.next();
            addUser(user);
        } 
        else if (choice == 2) {
            System.out.print("Enter user1: ");
            String u1 = sc.next();
            System.out.print("Enter user2: ");
            String u2 = sc.next();
            addConnection(u1, u2);
        } 
        else if (choice == 3) {
            System.out.println(graph);
        } 
        else if (choice == 4) {
            System.out.print("Enter user: ");
            String user = sc.next();
            showFriends(user);
        } 
        
       else if (choice == 5) {
    System.out.print("Start: ");
    String start = sc.next();

    System.out.print("End: ");
    String end = sc.next();

    List<String> path = shortestPath(start, end);

    if (path.isEmpty()) {
        System.out.println("No path found");
    } else {
        System.out.println("Shortest path: " + path);
    }
}
else if (choice == 6) {
    break;
}
else {
    System.out.println("Invalid choice");
}
    }
}

        
    

    public static void main(String[] args) {
        GraphApp g = new GraphApp();
        g.menu();
    }
}

   