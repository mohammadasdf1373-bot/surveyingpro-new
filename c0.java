package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.Editable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class c0 implements ActionMode.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ActionMode.Callback f2185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f2186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f2187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f2188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2190f = false;

    c0(ActionMode.Callback callback, TextView textView) {
        this.f2185a = callback;
        this.f2186b = textView;
    }

    private Intent a() {
        return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
    }

    private Intent b(ResolveInfo resolveInfo, TextView textView) {
        Intent intentPutExtra = a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !e(textView));
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
    }

    private List c(Context context, PackageManager packageManager) {
        ArrayList arrayList = new ArrayList();
        if (context instanceof Activity) {
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(a(), 0)) {
                if (f(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
        }
        return arrayList;
    }

    private boolean e(TextView textView) {
        return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
    }

    private boolean f(ResolveInfo resolveInfo, Context context) {
        if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
            return true;
        }
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        if (!activityInfo.exported) {
            return false;
        }
        String str = activityInfo.permission;
        return str == null || context.checkSelfPermission(str) == 0;
    }

    private void g(Menu menu) {
        Context context = this.f2186b.getContext();
        PackageManager packageManager = context.getPackageManager();
        boolean z10 = this.f2190f;
        Class<?> cls = Integer.TYPE;
        if (!z10) {
            this.f2190f = true;
            try {
                Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                this.f2187c = cls2;
                this.f2188d = cls2.getDeclaredMethod("removeItemAt", cls);
                this.f2189e = true;
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                this.f2187c = null;
                this.f2188d = null;
                this.f2189e = false;
            }
        }
        try {
            Method declaredMethod = (this.f2189e && this.f2187c.isInstance(menu)) ? this.f2188d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
            for (int size = menu.size() - 1; size >= 0; size--) {
                MenuItem item = menu.getItem(size);
                if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                    declaredMethod.invoke(menu, Integer.valueOf(size));
                }
            }
            List listC = c(context, packageManager);
            for (int i10 = 0; i10 < listC.size(); i10++) {
                ResolveInfo resolveInfo = (ResolveInfo) listC.get(i10);
                menu.add(0, 0, i10 + 100, resolveInfo.loadLabel(packageManager)).setIntent(b(resolveInfo, this.f2186b)).setShowAsAction(1);
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
        }
    }

    ActionMode.Callback d() {
        return this.f2185a;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f2185a.onActionItemClicked(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.f2185a.onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        this.f2185a.onDestroyActionMode(actionMode);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        g(menu);
        return this.f2185a.onPrepareActionMode(actionMode, menu);
    }
}
