package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f5456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f5457b;

    c0(JSONObject jSONObject) {
        this.f5456a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
        this.f5457b = jSONObjectOptJSONObject != null ? new b0(jSONObjectOptJSONObject) : null;
    }
}
