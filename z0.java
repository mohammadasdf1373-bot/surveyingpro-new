package androidx.core.app;

import android.app.Notification;
import android.graphics.drawable.Icon;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class z0 {
    static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
        bigPictureStyle.bigPicture(icon);
    }

    static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        bigPictureStyle.setContentDescription(charSequence);
    }

    static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
        bigPictureStyle.showBigPictureWhenCollapsed(z10);
    }
}
