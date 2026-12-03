package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class s0 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewGroup f2657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f2658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2661f;

    s0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f2661f = true;
        this.f2657b = viewGroup;
        this.f2658c = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public boolean getTransformation(long j10, Transformation transformation) {
        this.f2661f = true;
        if (this.f2659d) {
            return !this.f2660e;
        }
        if (!super.getTransformation(j10, transformation)) {
            this.f2659d = true;
            b0.b1.a(this.f2657b, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f2659d || !this.f2661f) {
            this.f2657b.endViewTransition(this.f2658c);
            this.f2660e = true;
        } else {
            this.f2661f = false;
            this.f2657b.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long j10, Transformation transformation, float f10) {
        this.f2661f = true;
        if (this.f2659d) {
            return !this.f2660e;
        }
        if (!super.getTransformation(j10, transformation, f10)) {
            this.f2659d = true;
            b0.b1.a(this.f2657b, this);
        }
        return true;
    }
}
