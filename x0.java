package androidx.recyclerview.widget;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SparseIntArray f3395a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final SparseIntArray f3396b = new SparseIntArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3397c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3398d = false;

    static int a(SparseIntArray sparseIntArray, int i10) {
        int size = sparseIntArray.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            if (sparseIntArray.keyAt(i12) < i10) {
                i11 = i12 + 1;
            } else {
                size = i12 - 1;
            }
        }
        int i13 = i11 - 1;
        if (i13 < 0 || i13 >= sparseIntArray.size()) {
            return -1;
        }
        return sparseIntArray.keyAt(i13);
    }

    int b(int i10, int i11) {
        if (!this.f3398d) {
            return d(i10, i11);
        }
        int i12 = this.f3396b.get(i10, -1);
        if (i12 != -1) {
            return i12;
        }
        int iD = d(i10, i11);
        this.f3396b.put(i10, iD);
        return iD;
    }

    int c(int i10, int i11) {
        if (!this.f3397c) {
            return e(i10, i11);
        }
        int i12 = this.f3395a.get(i10, -1);
        if (i12 != -1) {
            return i12;
        }
        int iE = e(i10, i11);
        this.f3395a.put(i10, iE);
        return iE;
    }

    public int d(int i10, int i11) {
        int i12;
        int i13;
        int iC;
        int iA;
        if (!this.f3398d || (iA = a(this.f3396b, i10)) == -1) {
            i12 = 0;
            i13 = 0;
            iC = 0;
        } else {
            i12 = this.f3396b.get(iA);
            i13 = iA + 1;
            iC = c(iA, i11) + f(iA);
            if (iC == i11) {
                i12++;
                iC = 0;
            }
        }
        int iF = f(i10);
        while (i13 < i10) {
            int iF2 = f(i13);
            iC += iF2;
            if (iC == i11) {
                i12++;
                iC = 0;
            } else if (iC > i11) {
                i12++;
                iC = iF2;
            }
            i13++;
        }
        return iC + iF > i11 ? i12 + 1 : i12;
    }

    public abstract int e(int i10, int i11);

    public abstract int f(int i10);

    public void g() {
        this.f3396b.clear();
    }

    public void h() {
        this.f3395a.clear();
    }
}
