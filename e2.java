package b0;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class e2 {
    static CharSequence a(View view) {
        return view.getStateDescription();
    }

    static void b(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
