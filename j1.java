package androidx.core.app;

import android.app.Notification;
import android.media.AudioAttributes;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class j1 {
    static Notification.Builder a(Notification.Builder builder, String str) {
        return builder.addPerson(str);
    }

    static Notification.Builder b(Notification.Builder builder, String str) {
        return builder.setCategory(str);
    }

    static Notification.Builder c(Notification.Builder builder, int i10) {
        return builder.setColor(i10);
    }

    static Notification.Builder d(Notification.Builder builder, Notification notification) {
        return builder.setPublicVersion(notification);
    }

    static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
        return builder.setSound(uri, (AudioAttributes) obj);
    }

    static Notification.Builder f(Notification.Builder builder, int i10) {
        return builder.setVisibility(i10);
    }
}
