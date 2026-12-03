package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class r0 {
    static boolean a(RemoteInput remoteInput) {
        return remoteInput.getAllowFreeFormInput();
    }

    static CharSequence[] b(RemoteInput remoteInput) {
        return remoteInput.getChoices();
    }

    static Bundle c(Notification.Action action) {
        return action.getExtras();
    }

    static Bundle d(RemoteInput remoteInput) {
        return remoteInput.getExtras();
    }

    static String e(Notification notification) {
        return notification.getGroup();
    }

    static CharSequence f(RemoteInput remoteInput) {
        return remoteInput.getLabel();
    }

    static RemoteInput[] g(Notification.Action action) {
        return action.getRemoteInputs();
    }

    static String h(RemoteInput remoteInput) {
        return remoteInput.getResultKey();
    }

    static String i(Notification notification) {
        return notification.getSortKey();
    }
}
