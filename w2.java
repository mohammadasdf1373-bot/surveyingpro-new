package androidx.appcompat.widget;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Field f1721a;

    static {
        Field declaredField = null;
        try {
            declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e10) {
            e10.printStackTrace();
        }
        f1721a = declaredField;
    }

    static boolean a(AbsListView absListView) {
        Field field = f1721a;
        if (field == null) {
            return false;
        }
        try {
            return field.getBoolean(absListView);
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    static void b(AbsListView absListView, boolean z10) {
        Field field = f1721a;
        if (field != null) {
            try {
                field.set(absListView, Boolean.valueOf(z10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            }
        }
    }
}
