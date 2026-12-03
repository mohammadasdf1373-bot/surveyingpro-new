package b6;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes2.dex */
public class h0 implements j6.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f4203c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f4204a = f4203c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile j6.b f4205b;

    public h0(j6.b bVar) {
        this.f4205b = bVar;
    }

    @Override // j6.b
    public Object get() {
        Object obj;
        Object obj2 = this.f4204a;
        Object obj3 = f4203c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f4204a;
                if (obj == obj3) {
                    obj = this.f4205b.get();
                    this.f4204a = obj;
                    this.f4205b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
