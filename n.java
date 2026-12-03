package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Iterator, cb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1900d;

    public n(int i10) {
        this.f1898b = i10;
    }

    protected abstract Object a(int i10);

    protected abstract void b(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1899c < this.f1898b;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.f1899c);
        this.f1899c++;
        this.f1900d = true;
        return objA;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f1900d) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f1899c - 1;
        this.f1899c = i10;
        b(i10);
        this.f1898b--;
        this.f1900d = false;
    }
}
