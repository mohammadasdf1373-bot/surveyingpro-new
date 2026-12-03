package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3195e;

    j0() {
    }

    int a() {
        return Math.min(this.f3193c - this.f3191a, this.f3194d - this.f3192b);
    }

    boolean b() {
        return this.f3194d - this.f3192b != this.f3193c - this.f3191a;
    }

    boolean c() {
        return this.f3194d - this.f3192b > this.f3193c - this.f3191a;
    }

    e0 d() {
        if (!b()) {
            int i10 = this.f3191a;
            return new e0(i10, this.f3192b, this.f3193c - i10);
        }
        if (this.f3195e) {
            return new e0(this.f3191a, this.f3192b, a());
        }
        return c() ? new e0(this.f3191a, this.f3192b + 1, a()) : new e0(this.f3191a + 1, this.f3192b, a());
    }
}
