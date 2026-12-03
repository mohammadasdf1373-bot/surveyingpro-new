package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
final class c extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f3619d;

    c(int i10) {
        this.f3619d = new ArrayList(i10);
    }

    private void c(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    void a(p pVar) {
        this.f3619d.add(pVar);
    }

    void b(p pVar) {
        this.f3619d.remove(pVar);
    }

    @Override // androidx.viewpager2.widget.p
    public void onPageScrollStateChanged(int i10) {
        try {
            Iterator it = this.f3619d.iterator();
            while (it.hasNext()) {
                ((p) it.next()).onPageScrollStateChanged(i10);
            }
        } catch (ConcurrentModificationException e10) {
            c(e10);
        }
    }

    @Override // androidx.viewpager2.widget.p
    public void onPageScrolled(int i10, float f10, int i11) {
        try {
            Iterator it = this.f3619d.iterator();
            while (it.hasNext()) {
                ((p) it.next()).onPageScrolled(i10, f10, i11);
            }
        } catch (ConcurrentModificationException e10) {
            c(e10);
        }
    }

    @Override // androidx.viewpager2.widget.p
    public void onPageSelected(int i10) {
        try {
            Iterator it = this.f3619d.iterator();
            while (it.hasNext()) {
                ((p) it.next()).onPageSelected(i10);
            }
        } catch (ConcurrentModificationException e10) {
            c(e10);
        }
    }
}
