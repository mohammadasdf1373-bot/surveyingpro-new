package com.aliyun.mbaas.tools;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class MbaasLog {
    private static final String MBAAS_TAG = "MBAAS_";
    private static boolean enableLog;

    public static void enableLog(boolean z10) {
        enableLog = z10;
    }

    public static boolean isEnableLog() {
        return enableLog;
    }

    protected static void logD(String str, String str2) {
        if (enableLog) {
            Log.d(MBAAS_TAG + str, str2);
        }
    }

    protected static void logE(String str, String str2) {
        if (enableLog) {
            Log.e(MBAAS_TAG + str, str2);
        }
    }

    protected static void logI(String str, String str2) {
        if (enableLog) {
            Log.i(MBAAS_TAG + str, str2);
        }
    }

    protected static void logV(String str, String str2) {
        if (enableLog) {
            Log.v(MBAAS_TAG + str, str2);
        }
    }

    protected static void logW(String str, String str2) {
        if (enableLog) {
            Log.w(MBAAS_TAG + str, str2);
        }
    }
}
