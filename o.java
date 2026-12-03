package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static ColorStateList a(ImageView imageView) {
        return n.a(imageView);
    }

    public static PorterDuff.Mode b(ImageView imageView) {
        return n.b(imageView);
    }

    public static void c(ImageView imageView, ColorStateList colorStateList) {
        n.c(imageView, colorStateList);
    }

    public static void d(ImageView imageView, PorterDuff.Mode mode) {
        n.d(imageView, mode);
    }
}
