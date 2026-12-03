package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class m implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final g1 f3248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3249b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3250c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f3251d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f3252e = null;

    public m(g1 g1Var) {
        this.f3248a = g1Var;
    }

    @Override // androidx.recyclerview.widget.g1
    public void a(int i10, int i11) {
        int i12;
        if (this.f3249b == 1 && i10 >= (i12 = this.f3250c)) {
            int i13 = this.f3251d;
            if (i10 <= i12 + i13) {
                this.f3251d = i13 + i11;
                this.f3250c = Math.min(i10, i12);
                return;
            }
        }
        e();
        this.f3250c = i10;
        this.f3251d = i11;
        this.f3249b = 1;
    }

    @Override // androidx.recyclerview.widget.g1
    public void b(int i10, int i11) {
        int i12;
        if (this.f3249b == 2 && (i12 = this.f3250c) >= i10 && i12 <= i10 + i11) {
            this.f3251d += i11;
            this.f3250c = i10;
        } else {
            e();
            this.f3250c = i10;
            this.f3251d = i11;
            this.f3249b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.g1
    public void c(int i10, int i11, Object obj) {
        int i12;
        if (this.f3249b == 3) {
            int i13 = this.f3250c;
            int i14 = this.f3251d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f3252e == obj) {
                this.f3250c = Math.min(i10, i13);
                this.f3251d = Math.max(i14 + i13, i12) - this.f3250c;
                return;
            }
        }
        e();
        this.f3250c = i10;
        this.f3251d = i11;
        this.f3252e = obj;
        this.f3249b = 3;
    }

    @Override // androidx.recyclerview.widget.g1
    public void d(int i10, int i11) {
        e();
        this.f3248a.d(i10, i11);
    }

    public void e() {
        int i10 = this.f3249b;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.f3248a.a(this.f3250c, this.f3251d);
        } else if (i10 == 2) {
            this.f3248a.b(this.f3250c, this.f3251d);
        } else if (i10 == 3) {
            this.f3248a.c(this.f3250c, this.f3251d, this.f3252e);
        }
        this.f3252e = null;
        this.f3249b = 0;
    }
}
