package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
final class u2 extends Writer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f2673c = new StringBuilder(128);

    u2(String str) {
        this.f2672b = str;
    }

    private void d() {
        if (this.f2673c.length() > 0) {
            Log.d(this.f2672b, this.f2673c.toString());
            StringBuilder sb2 = this.f2673c;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        d();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        d();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                d();
            } else {
                this.f2673c.append(c10);
            }
        }
    }
}
