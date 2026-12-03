package androidx.appcompat.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class h3 {
    static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
        return popupWindow.getMaxAvailableHeight(view, i10, z10);
    }
}
