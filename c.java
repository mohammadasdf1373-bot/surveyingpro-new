package androidx.core.app;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class c {
    static void a(Activity activity, String[] strArr, int i10) {
        activity.requestPermissions(strArr, i10);
    }

    static boolean b(Activity activity, String str) {
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
