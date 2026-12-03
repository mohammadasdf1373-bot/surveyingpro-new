package b6;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f4179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4181c;

    private b0(Class cls, int i10, int i11) {
        this.f4179a = (Class) n0.c(cls, "Null dependency anInterface.");
        this.f4180b = i10;
        this.f4181c = i11;
    }

    private static String a(int i10) {
        if (i10 == 0) {
            return DevicePublicKeyStringDef.DIRECT;
        }
        if (i10 == 1) {
            return "provider";
        }
        if (i10 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i10);
    }

    public static b0 g(Class cls) {
        return new b0(cls, 0, 1);
    }

    public static b0 h(Class cls) {
        return new b0(cls, 1, 0);
    }

    public static b0 i(Class cls) {
        return new b0(cls, 1, 1);
    }

    public static b0 j(Class cls) {
        return new b0(cls, 2, 0);
    }

    public Class b() {
        return this.f4179a;
    }

    public boolean c() {
        return this.f4181c == 2;
    }

    public boolean d() {
        return this.f4181c == 0;
    }

    public boolean e() {
        return this.f4180b == 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f4179a == b0Var.f4179a && this.f4180b == b0Var.f4180b && this.f4181c == b0Var.f4181c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f4180b == 2;
    }

    public int hashCode() {
        return ((((this.f4179a.hashCode() ^ 1000003) * 1000003) ^ this.f4180b) * 1000003) ^ this.f4181c;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f4179a);
        sb2.append(", type=");
        int i10 = this.f4180b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        sb2.append(a(this.f4181c));
        sb2.append("}");
        return sb2.toString();
    }
}
