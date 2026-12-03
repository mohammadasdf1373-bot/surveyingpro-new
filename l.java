package a4;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
enum l {
    target,
    root,
    nth_child,
    nth_last_child,
    nth_of_type,
    nth_last_of_type,
    first_child,
    last_child,
    first_of_type,
    last_of_type,
    only_child,
    only_of_type,
    empty,
    not,
    lang,
    link,
    visited,
    hover,
    active,
    focus,
    enabled,
    disabled,
    checked,
    indeterminate,
    UNSUPPORTED;

    private static final Map A = new HashMap();

    static {
        for (l lVar : values()) {
            if (lVar != UNSUPPORTED) {
                A.put(lVar.name().replace('_', '-'), lVar);
            }
        }
    }

    public static l a(String str) {
        l lVar = (l) A.get(str);
        return lVar != null ? lVar : UNSUPPORTED;
    }
}
