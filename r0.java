package androidx.fragment.app;

import android.animation.Animator;
import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Animation f2648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Animator f2649b;

    r0(Animation animation) {
        this.f2648a = animation;
        this.f2649b = null;
        if (animation == null) {
            throw new IllegalStateException("Animation cannot be null");
        }
    }

    r0(Animator animator) {
        this.f2648a = null;
        this.f2649b = animator;
        if (animator == null) {
            throw new IllegalStateException("Animator cannot be null");
        }
    }
}
