package com.apm.insight.k;

import java.io.DataOutputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class f extends DataOutputStream {
    public f(OutputStream outputStream) {
        super(outputStream);
    }

    public final void a() {
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
