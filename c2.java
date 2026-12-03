package androidx.core.app;

import android.app.RemoteInput;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class c2 {
    static RemoteInput.Builder a(RemoteInput.Builder builder, String str, boolean z10) {
        return builder.setAllowDataType(str, z10);
    }
}
