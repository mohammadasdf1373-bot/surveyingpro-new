package androidx.core.app;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
final class h0 extends i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JobInfo f2023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JobScheduler f2024e;

    h0(Context context, ComponentName componentName, int i10) {
        super(componentName);
        a(i10);
        this.f2023d = new JobInfo.Builder(i10, this.f2031a).setOverrideDeadline(0L).build();
        this.f2024e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }
}
