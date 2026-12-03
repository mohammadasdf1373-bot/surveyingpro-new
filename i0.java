package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5551f;

    i0(JSONObject jSONObject) {
        this.f5549d = jSONObject.optString("billingPeriod");
        this.f5548c = jSONObject.optString("priceCurrencyCode");
        this.f5546a = jSONObject.optString("formattedPrice");
        this.f5547b = jSONObject.optLong("priceAmountMicros");
        this.f5551f = jSONObject.optInt("recurrenceMode");
        this.f5550e = jSONObject.optInt("billingCycleCount");
    }
}
