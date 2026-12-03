package androidx.exifinterface.media;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2366d;

    d(String str, int i10, int i11) {
        this.f2364b = str;
        this.f2363a = i10;
        this.f2365c = i11;
        this.f2366d = -1;
    }

    boolean a(int i10) {
        int i11;
        int i12 = this.f2365c;
        if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f2366d) == i10) {
            return true;
        }
        if ((i12 == 4 || i11 == 4) && i10 == 3) {
            return true;
        }
        if ((i12 == 9 || i11 == 9) && i10 == 8) {
            return true;
        }
        return (i12 == 12 || i11 == 12) && i10 == 11;
    }

    d(String str, int i10, int i11, int i12) {
        this.f2364b = str;
        this.f2363a = i10;
        this.f2365c = i11;
        this.f2366d = i12;
    }
}
