package androidx.core.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class s {
    public static void a(View view, float f10) {
        try {
            view.setFrameContentVelocity(f10);
        } catch (LinkageError unused) {
        }
    }
}
