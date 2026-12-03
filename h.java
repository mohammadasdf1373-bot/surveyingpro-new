package a5;

import com.glodon.drawingexplorer.viewer.geo.GVector2d;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static void a(GVector2d gVector2d, GVector2d gVector2d2, double d10) {
        GVector2d gVector2dSub = gVector2d.sub(gVector2d2);
        double dSin = Math.sin(d10);
        double dCos = Math.cos(d10);
        double d11 = gVector2dSub.f8165x;
        double d12 = gVector2dSub.f8166y;
        gVector2d.set((d11 * dCos) - (d12 * dSin), (d11 * dSin) + (d12 * dCos));
    }
}
