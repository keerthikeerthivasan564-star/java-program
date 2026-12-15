import java.util.Arrays;
import java.util.Comparator;

public static void rankPlayers(String[] players, int[] scores) {
    Integer[] indexes = new Integer[players.length];

    for (int i = 0; i < indexes.length; i++) {
        indexes[i] = i;
    }

    Arrays.sort(indexes, Comparator
        .comparingInt((Integer i) -> scores[i])
        .reversed()
        .thenComparing(i -> players[i], String.CASE_INSENSITIVE_ORDER));

    String[] sortedPlayers = new String[players.length];

    for (int i = 0; i < indexes.length; i++) {
        sortedPlayers[i] = players[indexes[i]];
    }

    System.arraycopy(sortedPlayers, 0, players, 0, players.length);
}
