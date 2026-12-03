package androidx.core.app;

import android.app.Notification;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class m1 {
    static Notification.Builder a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    static Notification.Builder b(Notification.Builder builder, int i10) {
        return builder.setBadgeIconType(i10);
    }

    static Notification.Builder c(Notification.Builder builder, boolean z10) {
        return builder.setColorized(z10);
    }

    static Notification.Builder d(Notification.Builder builder, int i10) {
        return builder.setGroupAlertBehavior(i10);
    }

    static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSettingsText(charSequence);
    }

    static Notification.Builder f(Notification.Builder builder, String str) {
        return builder.setShortcutId(str);
    }

    static Notification.Builder g(Notification.Builder builder, long j10) {
        return builder.setTimeoutAfter(j10);
    }
}
