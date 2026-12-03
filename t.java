package a5;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static byte a(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        if (i10 >= 0) {
            return (byte) i10;
        }
        throw new EOFException();
    }

    public static double b(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[8];
        inputStream.read(bArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getDouble();
    }

    public static float c(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4];
        inputStream.read(bArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getFloat();
    }

    public static int d(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4];
        inputStream.read(bArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getInt();
    }

    public static short e(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[2];
        inputStream.read(bArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getShort();
    }

    public static String f(InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        inputStream.read(bArr, 0, i10);
        return new String(bArr, "UTF-8");
    }

    public static String g(InputStream inputStream, int i10) throws IOException {
        int iA;
        if (i10 == 1) {
            iA = a(inputStream);
        } else if (i10 != 2) {
            iA = i10 != 4 ? 0 : d(inputStream);
        } else {
            iA = e(inputStream);
        }
        return iA > 0 ? f(inputStream, iA) : "";
    }

    public static void h(OutputStream outputStream, double d10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putDouble(d10);
        outputStream.write(byteBufferAllocate.array());
    }

    public static void i(OutputStream outputStream, float f10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putFloat(f10);
        outputStream.write(byteBufferAllocate.array());
    }

    public static void j(OutputStream outputStream, int i10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        outputStream.write(byteBufferAllocate.array());
    }

    public static void k(OutputStream outputStream, short s10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(s10);
        outputStream.write(byteBufferAllocate.array());
    }

    public static void l(OutputStream outputStream, String str, int i10) throws IOException {
        int length = str != null ? str.getBytes().length : 0;
        if (i10 == 1) {
            outputStream.write(new byte[]{(byte) length});
        } else if (i10 == 2) {
            k(outputStream, (short) length);
        } else if (i10 == 4) {
            j(outputStream, length);
        }
        if (length > 0) {
            outputStream.write(str.getBytes());
        }
    }
}
