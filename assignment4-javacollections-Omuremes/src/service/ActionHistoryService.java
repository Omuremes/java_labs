package service;

import java.util.ArrayDeque;
import java.util.Iterator;

public class ActionHistoryService {

    private ArrayDeque<String> actions = new ArrayDeque<>();

    public void initializeActions() {
        if (!actions.isEmpty()) {
            return;
        }
        actions.addLast("Submitted Assignment");
        actions.addLast("Dropped Course");
        actions.addLast("Registered Course");
        actions.addLast("Updated Profile");
    }

    public void undoLastAction() {
        if (actions.isEmpty()) {
            System.out.println("No actions to undo.");
            return;
        }
        String removed = actions.removeLast();
        System.out.println("Undo action: " + removed);
    }

    public void addRequestedTranscript() {
        if (!actions.contains("Requested Transcript")) {
            actions.addLast("Requested Transcript");
        }
    }

    public void showFirstAndLast() {
        if (actions.isEmpty()) {
            System.out.println("Action history is empty.");
            return;
        }
        System.out.println("First action: " + actions.peekFirst());
        System.out.println("Last action: " + actions.peekLast());
    }

    public void printHistory() {
        if (actions.isEmpty()) {
            System.out.println("No action history to display.");
            return;
        }
        Iterator<String> iterator = actions.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
