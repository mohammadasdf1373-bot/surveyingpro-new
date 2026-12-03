package com.aliyun.mbaas.oss.util;

import android.util.Pair;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
final class a implements Comparator {
    a() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Pair pair, Pair pair2) {
        return ((String) pair.first).compareTo((String) pair2.first);
    }
}
