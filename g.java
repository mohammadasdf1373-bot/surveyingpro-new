package a5;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static double a(double d10, double d11) {
        while (Double.compare(d10, -d11) < 0) {
            d10 += 6.283185307179586d;
        }
        while (Double.compare(d10, 6.283185307179586d + d11) > 0) {
            d10 -= 6.283185307179586d;
        }
        return d10;
    }
}
