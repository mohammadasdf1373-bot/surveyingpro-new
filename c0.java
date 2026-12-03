package b6;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes2.dex */
public class c0 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4183b;

    public c0(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f4183b = list;
    }
}
