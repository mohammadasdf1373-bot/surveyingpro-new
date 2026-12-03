package androidx.fragment.app;

import android.transition.Transition;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class p2 {
    static void a(Transition transition, Transition.TransitionListener transitionListener) {
        transition.addListener(transitionListener);
    }

    static void b(Transition transition, Transition.TransitionListener transitionListener) {
        transition.removeListener(transitionListener);
    }
}
