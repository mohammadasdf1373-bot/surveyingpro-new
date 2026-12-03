package b0;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class c1 extends k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f3934a;

    c1(View view) {
        this.f3934a = view;
    }

    @Override // b0.k1
    void a() {
        View view = this.f3934a;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f3934a.getWindowToken(), 0);
        }
    }
}
