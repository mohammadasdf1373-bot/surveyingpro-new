package a4;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
enum p3 {
    svg,
    a,
    circle,
    clipPath,
    defs,
    desc,
    ellipse,
    g,
    image,
    line,
    linearGradient,
    marker,
    mask,
    path,
    pattern,
    polygon,
    polyline,
    radialGradient,
    rect,
    solidColor,
    stop,
    style,
    SWITCH,
    symbol,
    text,
    textPath,
    title,
    tref,
    tspan,
    use,
    view,
    UNSUPPORTED;

    private static final Map H = new HashMap();

    static {
        for (p3 p3Var : values()) {
            if (p3Var == SWITCH) {
                H.put("switch", p3Var);
            } else if (p3Var != UNSUPPORTED) {
                H.put(p3Var.name(), p3Var);
            }
        }
    }

    public static p3 a(String str) {
        p3 p3Var = (p3) H.get(str);
        return p3Var != null ? p3Var : UNSUPPORTED;
    }
}
