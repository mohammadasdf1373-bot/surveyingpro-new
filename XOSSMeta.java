package com.aliyun.mbaas.oss.model;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class XOSSMeta {
    private Map<String, String> headers = new HashMap();

    public void addXOSSMetaDirectly(String str, String str2) {
        this.headers.put(str, str2);
    }

    public Map<String, String> getXOSSMetaHeader() {
        return this.headers;
    }

    public List<Pair<String, String>> getXOSSMetaHeaderList() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.headers.keySet()) {
            arrayList.add(new Pair(str.toLowerCase(), this.headers.get(str)));
        }
        return arrayList;
    }
}
