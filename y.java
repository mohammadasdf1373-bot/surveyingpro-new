package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5709b;

    private y() {
    }

    public z a() {
        if (!this.f5708a) {
            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
        }
        return new z(true, this.f5709b);
    }

    public y b() {
        this.f5708a = true;
        return this;
    }
}
