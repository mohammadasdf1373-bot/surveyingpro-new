package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class k implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f3203b = new Handler(Looper.getMainLooper());

    k() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3203b.post(runnable);
    }
}
