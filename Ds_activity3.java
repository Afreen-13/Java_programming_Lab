import java.util.*;

public class Ds_activity3{

    // Graph - Followers
    static HashMap<String, ArrayList<String>> graph = new HashMap<>();

    // Max Heap - Discover Weekly
    static PriorityQueue<Song> heap =
        new PriorityQueue<>((a,b) -> b.score - a.score);

    // Queue - Notifications
    static Queue<String> notifications = new LinkedList<>();

    // Stack - Playback History
    static Stack<String> history = new Stack<>();

    static class Song {
        String name;
        int score;

        Song(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }

    static void follow(String user, String artist) {
        graph.putIfAbsent(user, new ArrayList<>());
        graph.get(user).add(artist);
        System.out.println(user + " followed " + artist);
    }

    static void followers(String artist) {
        System.out.println("Followers of " + artist + ":");
        for (String user : graph.keySet())
            if (graph.get(user).contains(artist))
                System.out.println(user);
    }

    static void addSong(String name, int score) {
        heap.add(new Song(name, score));
        System.out.println("Song added.");
    }

    static void discoverWeekly() {
        PriorityQueue<Song> temp = new PriorityQueue<>(heap);

        System.out.println("\nDiscover Weekly:");
        while (!temp.isEmpty()) {
            Song s = temp.poll();
            System.out.println(s.name + " - Score: " + s.score);
        }
    }

    static void addNotification(String n) {
        notifications.add(n);
        System.out.println("Notification added.");
    }

    static void readNotification() {
        if (notifications.isEmpty())
            System.out.println("No notifications.");
        else
            System.out.println("Notification: " + notifications.poll());
    }

    static void playSong(String song) {
        history.push(song);
        System.out.println("Playing: " + song);
    }

    static void previousSong() {
        if (history.size() > 1) {
            history.pop();
            System.out.println("Previous Song: " + history.peek());
        } else {
            System.out.println("No previous song.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n===== SPOTIFY MINI PROTOTYPE =====");
            System.out.println("1. Follow Artist");
            System.out.println("2. View Artist Followers");
            System.out.println("3. Add Song");
            System.out.println("4. Discover Weekly");
            System.out.println("5. Add Notification");
            System.out.println("6. Read Notification");
            System.out.println("7. Play Song");
            System.out.println("8. Previous Song");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("User: ");
                    String u = sc.nextLine();
                    System.out.print("Artist: ");
                    String a = sc.nextLine();
                    follow(u, a);
                    break;

                case 2:
                    System.out.print("Artist: ");
                    followers(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Song: ");
                    String s = sc.nextLine();
                    System.out.print("Score: ");
                    int score = sc.nextInt();
                    addSong(s, score);
                    break;

                case 4:
                    discoverWeekly();
                    break;

                case 5:
                    System.out.print("Notification: ");
                    addNotification(sc.nextLine());
                    break;

                case 6:
                    readNotification();
                    break;

                case 7:
                    System.out.print("Song: ");
                    playSong(sc.nextLine());
                    break;

                case 8:
                    previousSong();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 9);
    }
}