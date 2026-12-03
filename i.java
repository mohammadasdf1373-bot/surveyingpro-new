package androidx.appcompat.view;

import android.view.InflateException;
import android.view.MenuItem;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class i implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class[] f1103c = {MenuItem.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f1104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Method f1105b;

    public i(Object obj, String str) {
        this.f1104a = obj;
        Class<?> cls = obj.getClass();
        try {
            this.f1105b = cls.getMethod(str, f1103c);
        } catch (Exception e10) {
            InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
            inflateException.initCause(e10);
            throw inflateException;
        }
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        try {
            if (this.f1105b.getReturnType() == Boolean.TYPE) {
                return ((Boolean) this.f1105b.invoke(this.f1104a, menuItem)).booleanValue();
            }
            this.f1105b.invoke(this.f1104a, menuItem);
            return true;
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
