package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f5499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5500b;

    e0(JSONObject jSONObject) {
        this.f5499a = jSONObject.getLong("preorderReleaseTimeMillis");
        this.f5500b = jSONObject.getLong("preorderPresaleEndTimeMillis");
    }
}
