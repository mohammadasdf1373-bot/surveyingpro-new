package com.android.billingclient.api;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5564d = 0;

    /* synthetic */ k(j2 j2Var) {
    }

    static /* synthetic */ k b(k kVar) {
        kVar.f5563c = true;
        return kVar;
    }

    public l a() {
        boolean z10 = true;
        j2 j2Var = null;
        if (TextUtils.isEmpty(this.f5561a) && TextUtils.isEmpty(null)) {
            z10 = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f5562b);
        if (z10 && !zIsEmpty) {
            throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
        }
        if (!this.f5563c && !z10 && zIsEmpty) {
            throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        l lVar = new l(j2Var);
        lVar.f5575a = this.f5561a;
        lVar.f5577c = this.f5564d;
        lVar.f5576b = this.f5562b;
        return lVar;
    }
}
