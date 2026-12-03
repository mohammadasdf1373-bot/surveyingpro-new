package b0;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f3930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewTreeObserver f3931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f3932d;

    private b1(View view, Runnable runnable) {
        this.f3930b = view;
        this.f3931c = view.getViewTreeObserver();
        this.f3932d = runnable;
    }

    public static b1 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        b1 b1Var = new b1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(b1Var);
        view.addOnAttachStateChangeListener(b1Var);
        return b1Var;
    }

    public void b() {
        if (this.f3931c.isAlive()) {
            this.f3931c.removeOnPreDrawListener(this);
        } else {
            this.f3930b.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f3930b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f3932d.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3931c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
