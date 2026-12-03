package com.bykv.vk.openvk.preload.a.b;

import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6655a;

    public f(String str) {
        this.f6655a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f6655a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        String str = this.f6655a;
        String str2 = ((f) obj).f6655a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f6655a);
    }

    public final int hashCode() {
        return this.f6655a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f6655a);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.f6655a).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(this.f6655a);
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f6655a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f6655a).longValue();
        }
    }

    public final String toString() {
        return this.f6655a;
    }
}
