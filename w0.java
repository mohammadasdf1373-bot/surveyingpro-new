package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.LocusId;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class w0 {
    static boolean a(Notification notification) {
        return notification.getAllowSystemGeneratedContextualActions();
    }

    static Notification.BubbleMetadata b(Notification notification) {
        return notification.getBubbleMetadata();
    }

    static int c(RemoteInput remoteInput) {
        return remoteInput.getEditChoicesBeforeSending();
    }

    static LocusId d(Notification notification) {
        return notification.getLocusId();
    }

    static boolean e(Notification.Action action) {
        return action.isContextual();
    }
}
