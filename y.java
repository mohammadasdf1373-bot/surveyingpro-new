package androidx.profileinstaller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f2987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f2988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f2989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f2990d;

    y(int i10, int i11, long j10, long j11) {
        this.f2987a = i10;
        this.f2988b = i11;
        this.f2989c = j10;
        this.f2990d = j11;
    }

    static y a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            y yVar = new y(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return yVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f2987a);
            dataOutputStream.writeInt(this.f2988b);
            dataOutputStream.writeLong(this.f2989c);
            dataOutputStream.writeLong(this.f2990d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof y)) {
            y yVar = (y) obj;
            if (this.f2988b == yVar.f2988b && this.f2989c == yVar.f2989c && this.f2987a == yVar.f2987a && this.f2990d == yVar.f2990d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2988b), Long.valueOf(this.f2989c), Integer.valueOf(this.f2987a), Long.valueOf(this.f2990d));
    }
}
