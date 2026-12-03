package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6314a;

    k(j jVar) {
        this.f6314a = Collections.unmodifiableMap(new HashMap(jVar.f6313a));
    }

    public boolean a(Class cls) {
        return this.f6314a.containsKey(cls);
    }
}
