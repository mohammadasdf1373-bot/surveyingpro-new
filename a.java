package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f5982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5983b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5984c;

    a(Handler handler, long j10) {
        this.f5982a = handler;
        this.f5984c = j10;
    }

    final void a() {
        this.f5982a.post(this);
    }

    final long b() {
        return this.f5984c;
    }

    final void a(long j10) {
        if (j10 > 0) {
            this.f5982a.postDelayed(this, j10);
        } else {
            this.f5982a.post(this);
        }
    }
}
