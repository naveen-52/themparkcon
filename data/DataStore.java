package data;

import model.Visitor;
import model.Ride;
import model.Ticket;

import java.util.*;

public class DataStore {
    public static Map<Integer, Visitor> visitors = new HashMap<>();
    public static Map<Integer, Ride> rides = new HashMap<>();
    public static List<Ticket> tickets = new ArrayList<>();
}