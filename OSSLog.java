package com.aliyun.mbaas.oss.util;

import com.aliyun.mbaas.tools.MbaasLog;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class OSSLog extends MbaasLog {
    private static final String OSS_TAG = "OSS";

    public static void logD(String str) {
        MbaasLog.logD(OSS_TAG, str);
    }

    public static void logE(String str) {
        MbaasLog.logE(OSS_TAG, str);
    }

    public static void logI(String str) {
        MbaasLog.logI(OSS_TAG, str);
    }

    public static void logV(String str) {
        MbaasLog.logV(OSS_TAG, str);
    }

    public static void logW(String str) {
        MbaasLog.logW(OSS_TAG, str);
    }
}
