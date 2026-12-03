package androidx.exifinterface.media;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ByteOrder f2353f = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ByteOrder f2354g = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final DataInputStream f2355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteOrder f2356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f2358e;

    b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f2355b.available();
    }

    public int d() {
        return this.f2357d;
    }

    public long h() {
        return ((long) readInt()) & InternalZipConstants.ZIP_64_LIMIT;
    }

    public void i(ByteOrder byteOrder) {
        this.f2356c = byteOrder;
    }

    public void k(int i10) throws IOException {
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i10 - i11;
            int iSkip = (int) this.f2355b.skip(i12);
            if (iSkip <= 0) {
                if (this.f2358e == null) {
                    this.f2358e = new byte[8192];
                }
                iSkip = this.f2355b.read(this.f2358e, 0, Math.min(8192, i12));
                if (iSkip == -1) {
                    throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                }
            }
            i11 += iSkip;
        }
        this.f2357d += i11;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public int read() {
        this.f2357d++;
        return this.f2355b.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        this.f2357d++;
        return this.f2355b.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        this.f2357d++;
        int i10 = this.f2355b.read();
        if (i10 >= 0) {
            return (byte) i10;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() {
        this.f2357d += 2;
        return this.f2355b.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f2357d += i11;
        this.f2355b.readFully(bArr, i10, i11);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        this.f2357d += 4;
        int i10 = this.f2355b.read();
        int i11 = this.f2355b.read();
        int i12 = this.f2355b.read();
        int i13 = this.f2355b.read();
        if ((i10 | i11 | i12 | i13) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2356c;
        if (byteOrder == f2353f) {
            return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
        }
        if (byteOrder == f2354g) {
            return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
        }
        throw new IOException("Invalid byte order: " + this.f2356c);
    }

    @Override // java.io.DataInput
    public String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        this.f2357d += 8;
        int i10 = this.f2355b.read();
        int i11 = this.f2355b.read();
        int i12 = this.f2355b.read();
        int i13 = this.f2355b.read();
        int i14 = this.f2355b.read();
        int i15 = this.f2355b.read();
        int i16 = this.f2355b.read();
        int i17 = this.f2355b.read();
        if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2356c;
        if (byteOrder == f2353f) {
            return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
        }
        if (byteOrder == f2354g) {
            return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
        }
        throw new IOException("Invalid byte order: " + this.f2356c);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        this.f2357d += 2;
        int i10 = this.f2355b.read();
        int i11 = this.f2355b.read();
        if ((i10 | i11) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2356c;
        if (byteOrder == f2353f) {
            return (short) ((i11 << 8) + i10);
        }
        if (byteOrder == f2354g) {
            return (short) ((i10 << 8) + i11);
        }
        throw new IOException("Invalid byte order: " + this.f2356c);
    }

    @Override // java.io.DataInput
    public String readUTF() {
        this.f2357d += 2;
        return this.f2355b.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        this.f2357d++;
        return this.f2355b.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        this.f2357d += 2;
        int i10 = this.f2355b.read();
        int i11 = this.f2355b.read();
        if ((i10 | i11) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2356c;
        if (byteOrder == f2353f) {
            return (i11 << 8) + i10;
        }
        if (byteOrder == f2354g) {
            return (i10 << 8) + i11;
        }
        throw new IOException("Invalid byte order: " + this.f2356c);
    }

    @Override // java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public int skipBytes(int i10) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    b(InputStream inputStream, ByteOrder byteOrder) {
        this.f2356c = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f2355b = dataInputStream;
        dataInputStream.mark(0);
        this.f2357d = 0;
        this.f2356c = byteOrder;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f2355b.read(bArr, i10, i11);
        this.f2357d += i12;
        return i12;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.f2357d += bArr.length;
        this.f2355b.readFully(bArr);
    }
}
