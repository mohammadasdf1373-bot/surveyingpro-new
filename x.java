package b2;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f4153c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4155b;

    x(String str, String str2) {
        this.f4154a = str;
        this.f4155b = str2;
        f4153c.add(this);
    }
}
