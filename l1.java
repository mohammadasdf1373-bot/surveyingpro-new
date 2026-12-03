package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.asfun.jangod.base.Constants;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class l1 implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f991e;

    public l1(View view, String str) {
        this.f988b = view;
        this.f989c = str;
    }

    private void a(Context context) {
        String str;
        Method method;
        while (context != null) {
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(this.f989c, View.class)) != null) {
                    this.f990d = method;
                    this.f991e = context;
                    return;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        int id = this.f988b.getId();
        if (id == -1) {
            str = "";
        } else {
            str = " with id '" + this.f988b.getContext().getResources().getResourceEntryName(id) + Constants.STR_SINGLE_QUOTE;
        }
        throw new IllegalStateException("Could not find method " + this.f989c + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f988b.getClass() + str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        if (this.f990d == null) {
            a(this.f988b.getContext());
        }
        try {
            this.f990d.invoke(this.f991e, view);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
        } catch (InvocationTargetException e11) {
            throw new IllegalStateException("Could not execute method for android:onClick", e11);
        }
    }
}
