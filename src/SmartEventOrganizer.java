import java.util.*;

class Student {
    private String name;
    private String rollNo;

    public Student(String name, String rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    @Override
    public String toString() {
        return name + " (" + rollNo + ")";
    }
}

class Event {
    private String title;
    private String date;
    private String venue;
    private ArrayList<Student> participants;

    public Event(String title, String date, String venue) {
        this.title = title;
        this.date = date;
        this.venue = venue;
        this.participants = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void registerStudent(Student student) {
        participants.add(student);
    }

    public ArrayList<Student> getParticipants() {
        return participants;
    }

    @Override
    public String toString() {
        return "Event: " + title + " | Date: " + date + " | Venue: " + venue + " | Registered: " + participants.size();
    }
}

public class SmartEventOrganizer {
    private static ArrayList<Event> eventList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n==== Smart Event Organizer ====");
            System.out.println("1. Add New Event");
            System.out.println("2. View All Events");
            System.out.println("3. Register Student for Event");
            System.out.println("4. View Event Participants");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    addEvent();
                    break;
                case 2:
                    viewEvents();
                    break;
                case 3:
                    registerStudent();
                    break;
                case 4:
                    viewParticipants();
                    break;
                case 0:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private static void addEvent() {
        System.out.print("Enter Event Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Event Date (e.g., 2025-10-10): ");
        String date = scanner.nextLine();
        System.out.print("Enter Venue: ");
        String venue = scanner.nextLine();

        eventList.add(new Event(title, date, venue));
        System.out.println("Event added successfully!");
    }

    private static void viewEvents() {
        if (eventList.isEmpty()) {
            System.out.println("No events available.");
            return;
        }
        System.out.println("\n--- List of Events ---");
        int index = 1;
        for (Event event : eventList) {
            System.out.println(index++ + ". " + event);
        }
    }

    private static void registerStudent() {
        if (eventList.isEmpty()) {
            System.out.println("No events available to register.");
            return;
        }
        viewEvents();
        System.out.print("Enter Event Number to register for: ");
        int eventNumber = scanner.nextInt();
        scanner.nextLine(); // clear newline

        if (eventNumber < 1 || eventNumber > eventList.size()) {
            System.out.println("Invalid event number.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine();

        Student student = new Student(name, roll);
        eventList.get(eventNumber - 1).registerStudent(student);
        System.out.println("Student registered successfully!");
    }

    private static void viewParticipants() {
        if (eventList.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        viewEvents();
        System.out.print("Enter Event Number to view participants: ");
        int eventNumber = scanner.nextInt();
        scanner.nextLine(); // clear newline

        if (eventNumber < 1 || eventNumber > eventList.size()) {
            System.out.println("Invalid event number.");
            return;
        }

        ArrayList<Student> participants = eventList.get(eventNumber - 1).getParticipants();
        System.out.println("\n--- Participants for Event: " + eventList.get(eventNumber - 1).getTitle() + " ---");
        if (participants.isEmpty()) {
            System.out.println("No participants registered yet.");
        } else {
            for (Student s : participants) {
                System.out.println("- " + s);
            }
        }
    }
}
