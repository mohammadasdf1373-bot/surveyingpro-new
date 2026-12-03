package androidx.exifinterface.media;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class f extends b {
    f(byte[] bArr) {
        super(bArr);
        this.f2355b.mark(Integer.MAX_VALUE);
    }

    public void l(long j10) throws IOException {
        int i10 = this.f2357d;
        if (i10 > j10) {
            this.f2357d = 0;
            this.f2355b.reset();
        } else {
            j10 -= (long) i10;
        }
        k((int) j10);
    }

    f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f2355b.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
