package androidx.appcompat.widget;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class s1 {
    static int a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    static void b(TextView textView, int i10, int i11, int i12, int i13) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
    }

    static void c(TextView textView, int[] iArr, int i10) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
    }

    static boolean d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
