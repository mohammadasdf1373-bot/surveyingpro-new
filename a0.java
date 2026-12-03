package androidx.core.widget;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class a0 {
    static String[] a(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    static PrecomputedText.Params b(TextView textView) {
        return textView.getTextMetricsParams();
    }

    static void c(TextView textView, int i10) {
        textView.setFirstBaselineToTopHeight(i10);
    }
}
