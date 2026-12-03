package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1459a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1460b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1461c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1462d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1463e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1464f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1465g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1466h = false;

    g4() {
    }

    public int a() {
        return this.f1465g ? this.f1459a : this.f1460b;
    }

    public int b() {
        return this.f1459a;
    }

    public int c() {
        return this.f1460b;
    }

    public int d() {
        return this.f1465g ? this.f1460b : this.f1459a;
    }

    public void e(int i10, int i11) {
        this.f1466h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1463e = i10;
            this.f1459a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1464f = i11;
            this.f1460b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f1465g) {
            return;
        }
        this.f1465g = z10;
        if (!this.f1466h) {
            this.f1459a = this.f1463e;
            this.f1460b = this.f1464f;
            return;
        }
        if (z10) {
            int i10 = this.f1462d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f1463e;
            }
            this.f1459a = i10;
            int i11 = this.f1461c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f1464f;
            }
            this.f1460b = i11;
            return;
        }
        int i12 = this.f1461c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f1463e;
        }
        this.f1459a = i12;
        int i13 = this.f1462d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f1464f;
        }
        this.f1460b = i13;
    }

    public void g(int i10, int i11) {
        this.f1461c = i10;
        this.f1462d = i11;
        this.f1466h = true;
        if (this.f1465g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1459a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1460b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1459a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1460b = i11;
        }
    }
}
