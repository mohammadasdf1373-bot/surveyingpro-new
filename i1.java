package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class i1 {
    static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
        return builder.addAction(action);
    }

    static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
        return builder.addExtras(bundle);
    }

    static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
        return builder.addRemoteInput(remoteInput);
    }

    static Notification.Action d(Notification.Action.Builder builder) {
        return builder.build();
    }

    static String e(Notification notification) {
        return notification.getGroup();
    }

    static Notification.Builder f(Notification.Builder builder, String str) {
        return builder.setGroup(str);
    }

    static Notification.Builder g(Notification.Builder builder, boolean z10) {
        return builder.setGroupSummary(z10);
    }

    static Notification.Builder h(Notification.Builder builder, boolean z10) {
        return builder.setLocalOnly(z10);
    }

    static Notification.Builder i(Notification.Builder builder, String str) {
        return builder.setSortKey(str);
    }
}
