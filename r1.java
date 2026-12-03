package androidx.appcompat.widget;

import android.os.LocaleList;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class r1 {
    static LocaleList a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    static void b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
