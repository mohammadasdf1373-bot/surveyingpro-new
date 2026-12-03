package androidx.core.app;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class u0 {
    static int a(Notification notification) {
        return notification.getBadgeIconType();
    }

    static String b(Notification notification) {
        return notification.getChannelId();
    }

    static int c(Notification notification) {
        return notification.getGroupAlertBehavior();
    }

    static CharSequence d(Notification notification) {
        return notification.getSettingsText();
    }

    static String e(Notification notification) {
        return notification.getShortcutId();
    }

    static long f(Notification notification) {
        return notification.getTimeoutAfter();
    }
}
