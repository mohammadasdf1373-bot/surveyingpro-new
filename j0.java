package androidx.core.app;

import android.app.LocaleManager;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class j0 {
    static LocaleList a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }
}
