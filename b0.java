package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5452c;

    b0(JSONObject jSONObject) {
        this.f5450a = jSONObject.optString("formattedDiscountAmount");
        this.f5451b = jSONObject.optLong("discountAmountMicros");
        this.f5452c = jSONObject.optString("discountAmountCurrencyCode");
    }
}
