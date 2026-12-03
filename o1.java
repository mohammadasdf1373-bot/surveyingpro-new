package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2842a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f2843b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f2844c = false;

    private static void b(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    final void a() {
        this.f2844c = true;
        Map map = this.f2842a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator it = this.f2842a.values().iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set set = this.f2843b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator it2 = this.f2843b.iterator();
                    while (it2.hasNext()) {
                        b((Closeable) it2.next());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        d();
    }

    Object c(String str) {
        Object obj;
        Map map = this.f2842a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            obj = this.f2842a.get(str);
        }
        return obj;
    }

    Object e(String str, Object obj) {
        Object obj2;
        synchronized (this.f2842a) {
            try {
                obj2 = this.f2842a.get(str);
                if (obj2 == null) {
                    this.f2842a.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj2 != null) {
            obj = obj2;
        }
        if (this.f2844c) {
            b(obj);
        }
        return obj;
    }

    protected void d() {
    }
}
