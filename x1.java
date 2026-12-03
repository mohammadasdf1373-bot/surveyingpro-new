package androidx.recyclerview.widget;

import android.database.Observable;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class x1 extends Observable {
    x1() {
    }

    public boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((y1) ((Observable) this).mObservers.get(size)).a();
        }
    }

    public void c(int i10, int i11) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((y1) ((Observable) this).mObservers.get(size)).d(i10, i11, 1);
        }
    }

    public void d(int i10, int i11) {
        e(i10, i11, null);
    }

    public void e(int i10, int i11, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((y1) ((Observable) this).mObservers.get(size)).b(i10, i11, obj);
        }
    }

    public void f(int i10, int i11) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((y1) ((Observable) this).mObservers.get(size)).c(i10, i11);
        }
    }

    public void g(int i10, int i11) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((y1) ((Observable) this).mObservers.get(size)).e(i10, i11);
        }
    }

    public void h() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((y1) ((Observable) this).mObservers.get(size)).f();
        }
    }
}
