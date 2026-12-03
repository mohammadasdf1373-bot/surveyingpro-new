package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f3318a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f3321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3322e;

    r3() {
    }

    void a(int i10) {
        this.f3318a = i10 | this.f3318a;
    }

    boolean b() {
        int i10 = this.f3318a;
        if ((i10 & 7) != 0 && (i10 & c(this.f3321d, this.f3319b)) == 0) {
            return false;
        }
        int i11 = this.f3318a;
        if ((i11 & 112) != 0 && (i11 & (c(this.f3321d, this.f3320c) << 4)) == 0) {
            return false;
        }
        int i12 = this.f3318a;
        if ((i12 & 1792) != 0 && (i12 & (c(this.f3322e, this.f3319b) << 8)) == 0) {
            return false;
        }
        int i13 = this.f3318a;
        return (i13 & 28672) == 0 || (i13 & (c(this.f3322e, this.f3320c) << 12)) != 0;
    }

    int c(int i10, int i11) {
        if (i10 > i11) {
            return 1;
        }
        return i10 == i11 ? 2 : 4;
    }

    void d() {
        this.f3318a = 0;
    }

    void e(int i10, int i11, int i12, int i13) {
        this.f3319b = i10;
        this.f3320c = i11;
        this.f3321d = i12;
        this.f3322e = i13;
    }
}
