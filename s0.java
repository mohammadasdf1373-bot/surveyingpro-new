package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5676c;

    /* synthetic */ s0(e3 e3Var) {
    }

    public t0 a() {
        String str = this.f5676c;
        if ("first_party".equals(str)) {
            throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
        }
        if (this.f5675b == null) {
            throw new IllegalArgumentException("Product id must be provided.");
        }
        if (str != null) {
            return new t0(this, null);
        }
        throw new IllegalArgumentException("Product type must be provided.");
    }

    public s0 b(String str) {
        this.f5675b = str;
        return this;
    }

    public s0 c(String str) {
        this.f5676c = str;
        return this;
    }
}
