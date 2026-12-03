package a5;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f519a = System.nanoTime();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f520b = 0;

    public void a() {
        this.f520b++;
        if (System.nanoTime() - this.f519a >= 1000000000) {
            Log.d("FPSCounter", "Fps: " + this.f520b);
            this.f520b = 0;
            this.f519a = System.nanoTime();
        }
    }
}
