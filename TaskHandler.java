package com.aliyun.mbaas.oss.storage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class TaskHandler {
    private AtomicBoolean cancelFlag;

    public TaskHandler(AtomicBoolean atomicBoolean) {
        this.cancelFlag = atomicBoolean;
    }

    public void cancel() {
        this.cancelFlag.set(true);
    }
}
