package b6;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes2.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f4247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4248b;

    public boolean equals(Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (zVar.f4247a.equals(this.f4247a) && zVar.f4248b == this.f4248b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4247a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f4248b).hashCode();
    }

    private z(Class cls, boolean z10) {
        this.f4247a = cls;
        this.f4248b = z10;
    }
}
