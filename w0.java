package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5702b = false;

    /* synthetic */ w0(f3 f3Var) {
    }

    public x0 a() {
        String str = this.f5701a;
        if (str == null) {
            throw new IllegalArgumentException("Product type must be set");
        }
        if (!this.f5702b || str.equals("subs")) {
            return new x0(this, null);
        }
        throw new IllegalArgumentException("includeSuspendedSubscriptions is only supported for subscription purchases");
    }

    public w0 b(String str) {
        this.f5701a = str;
        return this;
    }
}
