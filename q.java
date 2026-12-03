package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5659a;

    /* synthetic */ q(o2 o2Var) {
    }

    public r a() {
        String str = this.f5659a;
        if (str == null) {
            throw new IllegalArgumentException("Purchase token must be set");
        }
        r rVar = new r(null);
        rVar.f5671a = str;
        return rVar;
    }

    public q b(String str) {
        this.f5659a = str;
        return this;
    }
}
