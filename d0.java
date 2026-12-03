package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f3130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3131b;

    d0(int i10) {
        int[] iArr = new int[i10];
        this.f3130a = iArr;
        this.f3131b = iArr.length / 2;
    }

    int[] a() {
        return this.f3130a;
    }

    int b(int i10) {
        return this.f3130a[i10 + this.f3131b];
    }

    void c(int i10, int i11) {
        this.f3130a[i10 + this.f3131b] = i11;
    }
}
