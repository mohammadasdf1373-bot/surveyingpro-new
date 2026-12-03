package a2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d[] f19a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f21c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f22d;

    public c(String str, d[] dVarArr) {
        this.f20b = str;
        this.f21c = null;
        this.f19a = dVarArr;
        this.f22d = 0;
    }

    private void a(int i10) {
        if (i10 == this.f22d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + c(this.f22d) + " expected, but got " + c(i10));
    }

    private String c(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "Unknown" : "ArrayBuffer";
        }
        return "String";
    }

    public String b() {
        a(0);
        return this.f20b;
    }

    public c(byte[] bArr, d[] dVarArr) {
        Objects.requireNonNull(bArr);
        this.f21c = bArr;
        this.f20b = null;
        this.f19a = dVarArr;
        this.f22d = 1;
    }
}
