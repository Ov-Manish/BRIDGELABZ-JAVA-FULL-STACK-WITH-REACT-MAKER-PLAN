import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

public class HotelSystem {
    // Using ArrayList for confrimed Booking 
    private ArrayList<Booking<? extends Room>> bookings = new ArrayList<>();

    // Using Linked list for the WaitingList 
    private LinkedList<Booking<? extends Room>> waitingList = new LinkedList<>();

    // Using Stack SO we can implement the Undo Functinality like undo the Cancellation of the Room
    Stack<Booking<? extends Room>> UndoBooking = new Stack<>();

    // Using Queue for the Booking Request like first request will get the Room 
    Queue<Booking<? extends Room>> requestList = new LinkedList<>();

    // Using the Set for the Unique Guests 
    Set<Booking<? extends Room>> uniqueGuest = new HashSet<>();

    // Using Map for the Storing the Guest Data in Key Value Pair 
    Map<Class<? extends Room> , Integer> inventry = new HashMap<>();


    // Room Type Method for Inventory

    public void addRoomType(Class<? extends Room> type , int count){
        inventry.put(type, count);
    }

    // Request Booking Method 
    public <T extends Room > void requestBooking(Booking<T> booking){
        requestList.offer(booking);
    }



}
