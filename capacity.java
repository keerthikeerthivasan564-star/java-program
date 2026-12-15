import java.util.Arrays;

public static Event[] growQueue(Event[] current, int newCapacity) {

    if (newCapacity < current.length) {
        throw new IllegalArgumentException("Capacity too small");
    }

    return Arrays.copyOf(current, newCapacity);
}