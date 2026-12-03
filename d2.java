package androidx.core.app;

import android.app.RemoteInput;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class d2 {
    static RemoteInput.Builder a(RemoteInput.Builder builder, int i10) {
        return builder.setEditChoicesBeforeSending(i10);
    }
}
