package androidx.core.app;

import android.content.ComponentName;
import android.content.Context;
import android.os.PowerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
final class y extends i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f2085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PowerManager.WakeLock f2086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PowerManager.WakeLock f2087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f2088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2089h;

    y(Context context, ComponentName componentName) {
        super(componentName);
        this.f2085d = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f2086e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f2087f = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    @Override // androidx.core.app.i0
    public void b() {
        synchronized (this) {
            try {
                if (this.f2089h) {
                    if (this.f2088g) {
                        this.f2086e.acquire(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                    }
                    this.f2089h = false;
                    this.f2087f.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.core.app.i0
    public void c() {
        synchronized (this) {
            try {
                if (!this.f2089h) {
                    this.f2089h = true;
                    this.f2087f.acquire(TTAdConstant.AD_MAX_EVENT_TIME);
                    this.f2086e.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.core.app.i0
    public void d() {
        synchronized (this) {
            this.f2088g = false;
        }
    }
}
