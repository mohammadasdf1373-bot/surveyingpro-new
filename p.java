package androidx.appcompat.view;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class p {
    static void a(Window.Callback callback, boolean z10) {
        callback.onPointerCaptureChanged(z10);
    }
}
