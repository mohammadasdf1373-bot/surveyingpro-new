package androidx.browser.trusted;

import android.app.Notification;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f1874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1875d;

    h(String str, int i10, Notification notification, String str2) {
        this.f1872a = str;
        this.f1873b = i10;
        this.f1874c = notification;
        this.f1875d = str2;
    }

    public static h a(Bundle bundle) {
        j.a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
        j.a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
        j.a(bundle, "android.support.customtabs.trusted.NOTIFICATION");
        j.a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
        return new h(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
    }
}
