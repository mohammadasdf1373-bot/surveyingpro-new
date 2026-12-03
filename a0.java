package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5445b;

    a0(JSONObject jSONObject) {
        this.f5444a = jSONObject.getInt("commitmentPaymentsCount");
        this.f5445b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
    }
}
