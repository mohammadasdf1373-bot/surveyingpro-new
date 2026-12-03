package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5714e;

    y0(String str) {
        this.f5710a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f5711b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f5712c = strOptString;
        this.f5713d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f5714e = jSONObject.optString("serializedDocid");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y0) {
            return TextUtils.equals(this.f5710a, ((y0) obj).f5710a);
        }
        return false;
    }

    public int hashCode() {
        return this.f5710a.hashCode();
    }

    public String toString() {
        return "UnfetchedProduct{productId='" + this.f5711b + "', productType='" + this.f5712c + "', statusCode=" + this.f5713d + "}";
    }
}
