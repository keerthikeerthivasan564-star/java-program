import java.util.Arrays;

public static int firstDiffIndex(byte[] primary, byte[] replica) {
    return Arrays.mismatch(primary, replica);
}