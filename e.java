package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.appcompat.R$style;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f1084f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f1086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f1087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f1088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f1089e;

    public e(Context context, int i10) {
        super(context);
        this.f1085a = i10;
    }

    private Resources b() {
        if (this.f1089e == null) {
            Configuration configuration = this.f1088d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f1089e = super.getResources();
            } else {
                this.f1089e = createConfigurationContext(this.f1088d).getResources();
            }
        }
        return this.f1089e;
    }

    private void d() {
        boolean z10 = this.f1086b == null;
        if (z10) {
            this.f1086b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f1086b.setTo(theme);
            }
        }
        f(this.f1086b, this.f1085a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f1084f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f1084f = configuration2;
        }
        return configuration.equals(f1084f);
    }

    public void a(Configuration configuration) {
        if (this.f1089e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f1088d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f1088d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f1085a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f1087c == null) {
            this.f1087c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f1087c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1086b;
        if (theme != null) {
            return theme;
        }
        if (this.f1085a == 0) {
            this.f1085a = R$style.Theme_AppCompat_Light;
        }
        d();
        return this.f1086b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f1085a != i10) {
            this.f1085a = i10;
            d();
        }
    }

    public e(Context context, Resources.Theme theme) {
        super(context);
        this.f1086b = theme;
    }
}
