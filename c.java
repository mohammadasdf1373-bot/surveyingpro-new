package a0;

import net.asfun.jangod.base.Constants;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12b;

    public c(Object obj, Object obj2) {
        this.f11a = obj;
        this.f12b = obj2;
    }

    public static c a(Object obj, Object obj2) {
        return new c(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f11a, this.f11a) && b.a(cVar.f12b, this.f12b);
    }

    public int hashCode() {
        Object obj = this.f11a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f12b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f11a + Constants.STR_SPACE + this.f12b + "}";
    }
}
