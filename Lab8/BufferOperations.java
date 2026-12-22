
import java.nio.*;

public class BufferOperations {
    public static void main(String[] args) {

        // Filling Buffer
        ByteBuffer buffer = ByteBuffer.allocate(10);

        buffer.put((byte) 10);
        buffer.put((byte) 20);
        buffer.put((byte) 30);
        buffer.put((byte) 40);

        System.out.println("Filling Buffer:");
        System.out.println(buffer.position());

        // Draining Buffer
        buffer.flip();

        System.out.println("\nDraining Buffer:");
        while (buffer.hasRemaining()) {
            System.out.println(buffer.get());
        }

        // Duplicating Buffer
        buffer.clear();
        buffer.put((byte) 50);
        buffer.put((byte) 60);
        buffer.flip();

        ByteBuffer duplicate = buffer.duplicate();

        System.out.println("\nDuplicating Buffer:");
        while (duplicate.hasRemaining()) {
            System.out.println(duplicate.get());
        }

        // Slicing Buffer
        buffer.clear();
        buffer.put(new byte[]{10, 20, 30, 40, 50, 60});
        buffer.position(2);
        buffer.limit(5);

        ByteBuffer slice = buffer.slice();

        System.out.println("\nSlicing Buffer:");
        while (slice.hasRemaining()) {
            System.out.println(slice.get());
        }

        // Compact Buffer
        buffer.clear();
        buffer.put(new byte[]{10, 20, 30, 40, 50});
        buffer.flip();

        buffer.get();
        buffer.get();

        buffer.compact();

        System.out.println("\nCompact Buffer:");
        System.out.println("Position: " + buffer.position());
        System.out.println("Remaining data:");

        buffer.flip();
        while (buffer.hasRemaining()) {
            System.out.println(buffer.get());
        }
    }
}
