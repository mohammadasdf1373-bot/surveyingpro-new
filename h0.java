package androidx.appcompat.app;

import android.os.PowerManager;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class h0 {
    static boolean a(PowerManager powerManager) {
        return powerManager.isPowerSaveMode();
    }

    static String b(Locale locale) {
        return locale.toLanguageTag();
    }
}
