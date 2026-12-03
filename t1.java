package androidx.core.app;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f2079c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Set f2080d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f2081e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f2083b;

    private t1(Context context) {
        this.f2082a = context;
        this.f2083b = (NotificationManager) context.getSystemService("notification");
    }

    public static t1 b(Context context) {
        return new t1(context);
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return s1.a(this.f2083b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f2082a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f2082a.getApplicationInfo();
        String packageName = this.f2082a.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i10), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}
