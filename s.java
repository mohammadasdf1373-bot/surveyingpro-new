package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class s {
    static Object a(Context context, Class cls) {
        return context.getSystemService(cls);
    }

    static int b(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOpNoThrow(str, str2);
    }

    static String c(String str) {
        return AppOpsManager.permissionToOp(str);
    }
}
