package org.key0.FacadeAdapterObservator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SaveEventPublisher {
    private final List<SaveListener> listeners = new ArrayList<>();

    public void subscribe(SaveListener listener) {
        listeners.add(listener);
    }

    public void unsubscribe(SaveListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        for (SaveListener listener : listeners) {
            listener.onSave();
        }
    }

    public void startListening() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wpisz 's' i naciśnij Enter, aby zapisać (.java -> .txt), lub 'q' aby wyjść:");

        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
            if ("s".equalsIgnoreCase(input)) {
                System.out.println("[Publisher] Wykryto komendę zapisu! Powiadamiam obserwatorów...");
                notifyListeners();
            } else if ("q".equalsIgnoreCase(input)) {
                System.out.println("[Publisher] Zakończono nasłuchiwanie.");
                break;
            }
        }
    }
}
