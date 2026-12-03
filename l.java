package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
final class l extends View {
    l(Context context) {
        super(context);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    public int getWindowSystemUiVisibility() {
        return 0;
    }
}
