package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class b {
    static void a(Activity activity) {
        activity.finishAfterTransition();
    }

    static void b(Activity activity) {
        activity.postponeEnterTransition();
    }

    static void c(Activity activity, SharedElementCallback sharedElementCallback) {
        activity.setEnterSharedElementCallback(sharedElementCallback);
    }

    static void d(Activity activity, SharedElementCallback sharedElementCallback) {
        activity.setExitSharedElementCallback(sharedElementCallback);
    }

    static void e(Activity activity) {
        activity.startPostponedEnterTransition();
    }
}
