package a5;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class d extends InputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile byte[] f515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f518e = -1;

    public d(InputStream inputStream, int i10) {
        try {
            try {
                try {
                    this.f517d = i10;
                    if (i10 > 0) {
                        this.f515b = new byte[i10];
                        inputStream.read(this.f515b, 0, i10);
                        this.f516c = 0;
                    } else {
                        this.f516c = -1;
                    }
                    inputStream.close();
                } catch (IOException unused) {
                    this.f517d = 0;
                    this.f516c = -1;
                    inputStream.close();
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException unused3) {
            }
            throw th;
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f517d - this.f516c;
    }

    public int d() {
        return this.f516c;
    }

    public final boolean h() throws EOFException {
        int i10 = read();
        if (i10 >= 0) {
            return i10 != 0;
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        this.f518e = this.f516c;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        int i10 = this.f516c;
        if (i10 == -1) {
            return -1;
        }
        if (i10 >= this.f517d) {
            return -1;
        }
        byte[] bArr = this.f515b;
        int i11 = this.f516c;
        this.f516c = i11 + 1;
        return bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final byte readByte() throws EOFException {
        int i10 = read();
        if (i10 >= 0) {
            return (byte) i10;
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        int i10 = this.f518e;
        if (i10 < 0) {
            throw new IOException("Resetting to invalid mark");
        }
        this.f516c = i10;
    }
}
