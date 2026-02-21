import java.util.*;

class Room {
    private int roomNumber;
    private String category;
    private boolean available;

    public Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean status) {
        this.available = status;
    }
}

class Reservation {
    String customerName;
    String category;
    String checkIn;
    String checkOut;
    int roomNumber;

    public Reservation(String name, String category,
                       String checkIn, String checkOut,
                       int roomNumber) {

        this.customerName = name;
        this.category = category;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.roomNumber = roomNumber;
    }
}

public class Hotel {

    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Hotel() {

        // Add Rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    // ================= SEARCH =================
    public String searchRoom(String category) {

        StringBuilder result = new StringBuilder();
        int count = 0;

        for (Room room : rooms) {
            if (room.getCategory().equalsIgnoreCase(category)
                    && room.isAvailable()) {

                result.append("Room No: ")
                      .append(room.getRoomNumber())
                      .append("\n");

                count++;
            }
        }

        if (count == 0) {
            return "Available " + category + " Rooms:\n\nNo rooms available.";
        }

        return "Available " + category + " Rooms:\n\n" + result;
    }

    // ================= BOOK =================
    public String bookRoom(String name, String category,
                           String checkIn, String checkOut) {

        for (Room room : rooms) {

            if (room.getCategory().equalsIgnoreCase(category)
                    && room.isAvailable()) {

                room.setAvailable(false);

                Reservation reservation = new Reservation(
                        name, category, checkIn, checkOut,
                        room.getRoomNumber());

                reservations.add(reservation);

                return "Room Booked Successfully!\n"
                        + "Customer: " + name + "\n"
                        + "Room No: " + room.getRoomNumber();
            }
        }

        return "No rooms available in " + category + " category.";
    }

    // ================= VIEW =================
    public String viewReservation(String name) {

        for (Reservation r : reservations) {

            if (r.customerName.equalsIgnoreCase(name)) {

                return "Reservation Details:\n"
                        + "Customer: " + r.customerName + "\n"
                        + "Room No: " + r.roomNumber + "\n"
                        + "Category: " + r.category + "\n"
                        + "Check-In: " + r.checkIn + "\n"
                        + "Check-Out: " + r.checkOut;
            }
        }

        return "Reservation not found.";
    }

    // ================= CANCEL =================
    public String cancelReservation(String name) {

        Iterator<Reservation> iterator = reservations.iterator();

        while (iterator.hasNext()) {

            Reservation r = iterator.next();

            if (r.customerName.equalsIgnoreCase(name)) {

                // Make room available again
                for (Room room : rooms) {
                    if (room.getRoomNumber() == r.roomNumber) {
                        room.setAvailable(true);
                        break;
                    }
                }

                iterator.remove();
                return "Reservation cancelled successfully.";
            }
        }

        return "Reservation not found.";
    }
}