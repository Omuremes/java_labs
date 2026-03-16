package service;

import java.util.LinkedList;
import java.util.Iterator;

public class AppointmentService {

    private LinkedList<String> appointments = new LinkedList<>();

    public void initializeAppointments() {
        if (!appointments.isEmpty()) {
            return;
        }
        appointments.add("Meeting: Student A");
        appointments.add("Meeting: Student B");
        appointments.add("Meeting: Student C");
        appointments.addFirst("Urgent Meeting: Academic Probation");
    }

    public void cancelLast() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments to cancel.");
            return;
        }
        String removed = appointments.removeLast();
        System.out.println("Canceled appointment: " + removed);
    }

    public void showFirstAndLast() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }
        System.out.println("First appointment: " + appointments.getFirst());
        System.out.println("Last appointment: " + appointments.getLast());
    }

    public void printAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments to display.");
            return;
        }
        Iterator<String> iterator = appointments.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
