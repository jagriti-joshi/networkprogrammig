
import java.nio.*;
import java.nio.charset.*;

public class DataConversion {
    public static void main(String[] args) {

        // String to ByteBuffer
        String message = "Hello Java";

        ByteBuffer buffer =
            ByteBuffer.wrap(message.getBytes(
                StandardCharsets.UTF_8));

        System.out.println("String to ByteBuffer:");
        System.out.println(buffer.remaining());

        // ByteBuffer to String
        buffer.rewind();

        String converted = StandardCharsets.UTF_8
            .decode(buffer).toString();

        System.out.println("\nByteBuffer to String:");
        System.out.println(converted);

        // Integer to ByteBuffer
        ByteBuffer intBuffer = ByteBuffer.allocate(4);
        intBuffer.putInt(100);
        intBuffer.flip();

        System.out.println("\nInteger to ByteBuffer:");
        System.out.println(intBuffer.getInt());

        // Double to ByteBuffer
        ByteBuffer doubleBuffer = ByteBuffer.allocate(8);
        doubleBuffer.putDouble(25.5);
        doubleBuffer.flip();

        System.out.println("\nDouble to ByteBuffer:");
        System.out.println(doubleBuffer.getDouble());
    }
}
