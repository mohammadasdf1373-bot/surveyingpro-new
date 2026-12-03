package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f5651a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f5652b = 3000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f5653c = 30000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f5654d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f5655e = true;

    static int a() {
        return f5654d;
    }

    static long b() {
        return f5653c;
    }

    static long c() {
        return f5652b;
    }

    static void d(long j10) {
        f5653c = j10;
    }

    static void e(int i10) {
        f5654d = i10;
    }

    static void f(long j10) {
        f5652b = j10;
    }

    static void g(boolean z10) {
        f5651a = z10;
    }

    static void h(boolean z10) {
        f5655e = z10;
    }

    static boolean i() {
        return f5655e;
    }
}
