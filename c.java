package androidx.core.graphics.drawable;

import android.graphics.drawable.Icon;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class c {
    static int a(Object obj) {
        return ((Icon) obj).getResId();
    }

    static String b(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    static int c(Object obj) {
        return ((Icon) obj).getType();
    }

    static Uri d(Object obj) {
        return ((Icon) obj).getUri();
    }
}
