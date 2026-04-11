import java.util.*;

abstract class Room{
    int roomNumber;

    Room(int roomNumber){
        this.roomNumber = roomNumber;
    }

}

class DeluxeRoom extends Room{
    DeluxeRoom(int  room){
        super(room);
    }
}

class SuiteRoom extends Room{
    SuiteRoom(int room){
        super(room);
    }
}


public class Booking<T extends Room> {
    private T room;
    private String guestName;

    Booking(T room , String guestName){
        this.room = room;
        this.guestName = guestName;
    }

    public T getRoom(){
        return room;
    }

    public String getGuestName(){
        return guestName;
    }

    @Override
    public String toString(){
        return guestName + "-> Room "+ room.roomNumber + " (" + room.getClass().getSimpleName() + ")";
    }

    
}