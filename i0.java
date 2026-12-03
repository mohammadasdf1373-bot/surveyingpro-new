package androidx.core.app;

import android.content.ComponentName;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ComponentName f2031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2033c;

    i0(ComponentName componentName) {
        this.f2031a = componentName;
    }

    void a(int i10) {
        if (!this.f2032b) {
            this.f2032b = true;
            this.f2033c = i10;
        } else {
            if (this.f2033c == i10) {
                return;
            }
            throw new IllegalArgumentException("Given job ID " + i10 + " is different than previous " + this.f2033c);
        }
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }
}
