package androidx.exifinterface.media;

import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2368b;

    e(long j10, long j11) {
        if (j11 == 0) {
            this.f2367a = 0L;
            this.f2368b = 1L;
        } else {
            this.f2367a = j10;
            this.f2368b = j11;
        }
    }

    public double a() {
        return this.f2367a / this.f2368b;
    }

    public String toString() {
        return this.f2367a + InternalZipConstants.ZIP_FILE_SEPARATOR + this.f2368b;
    }
}
