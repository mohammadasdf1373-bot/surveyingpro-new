package com.apm.insight.l;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.asfun.jangod.base.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Writer f6088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f6089b = new ArrayList();

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6090a = new a("EMPTY_ARRAY", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f6091b = new a("NONEMPTY_ARRAY", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f6092c = new a("EMPTY_OBJECT", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f6093d = new a("DANGLING_KEY", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f6094e = new a("NONEMPTY_OBJECT", 4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f6095f = new a("NULL", 5);

        private a(String str, int i10) {
            super(str, i10);
        }
    }

    private h(Writer writer) {
        this.f6088a = writer;
    }

    private h a() {
        return a(a.f6090a, "[");
    }

    private h b() {
        a aVar = a.f6090a;
        return a("]");
    }

    private h c() {
        return a(a.f6092c, "{");
    }

    private h d() {
        a aVar = a.f6090a;
        return a("}");
    }

    private a e() {
        List<a> list = this.f6089b;
        return list.get(list.size() - 1);
    }

    private void f() throws JSONException, IOException {
        if (this.f6089b.isEmpty()) {
            return;
        }
        a aVarE = e();
        if (aVarE == a.f6090a) {
            a(a.f6091b);
            return;
        }
        if (aVarE == a.f6091b) {
            this.f6088a.write(44);
        } else if (aVarE == a.f6093d) {
            this.f6088a.write(StringUtils.PROCESS_POSTFIX_DELIMITER);
            a(a.f6094e);
        } else if (aVarE != a.f6095f) {
            throw new JSONException("Nesting problem");
        }
    }

    public final String toString() {
        return "";
    }

    private h a(a aVar, String str) throws JSONException, IOException {
        f();
        this.f6089b.add(aVar);
        this.f6088a.write(str);
        return this;
    }

    private void b(String str) throws IOException {
        this.f6088a.write(Constants.STR_DOUBLE_QUOTE);
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\f') {
                this.f6088a.write("\\f");
            } else if (cCharAt != '\r') {
                if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            this.f6088a.write("\\b");
                            continue;
                        case '\t':
                            this.f6088a.write("\\t");
                            continue;
                        case '\n':
                            this.f6088a.write("\\n");
                            continue;
                        default:
                            if (cCharAt <= 31) {
                                this.f6088a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                            }
                            break;
                    }
                } else {
                    this.f6088a.write(92);
                }
                this.f6088a.write(cCharAt);
            } else {
                this.f6088a.write("\\r");
            }
        }
        this.f6088a.write(Constants.STR_DOUBLE_QUOTE);
    }

    private h c(String str) throws JSONException, IOException {
        a aVarE = e();
        if (aVarE == a.f6094e) {
            this.f6088a.write(44);
        } else if (aVarE != a.f6092c) {
            throw new JSONException("Nesting problem");
        }
        a(a.f6093d);
        b(str);
        return this;
    }

    private h a(String str) throws IOException {
        e();
        List<a> list = this.f6089b;
        list.remove(list.size() - 1);
        this.f6088a.write(str);
        return this;
    }

    private void a(a aVar) {
        List<a> list = this.f6089b;
        list.set(list.size() - 1, aVar);
    }

    private h a(Object obj) throws JSONException, IOException {
        if (obj instanceof JSONArray) {
            a((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            a((JSONObject) obj);
            return this;
        }
        f();
        if (obj != null && obj != JSONObject.NULL) {
            if (obj instanceof Boolean) {
                this.f6088a.write(String.valueOf(obj));
                return this;
            }
            if (obj instanceof Number) {
                this.f6088a.write(JSONObject.numberToString((Number) obj));
                return this;
            }
            b(obj.toString());
            return this;
        }
        this.f6088a.write("null");
        return this;
    }

    public static void a(JSONObject jSONObject, Writer writer) throws JSONException, IOException {
        new h(writer).a(jSONObject);
        writer.flush();
    }

    public static void a(JSONArray jSONArray, Writer writer) throws IOException {
        new h(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) throws JSONException {
        c();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c(next).a(jSONObject.get(next));
        }
        d();
    }

    private void a(JSONArray jSONArray) {
        a();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            a(jSONArray.get(i10));
        }
        b();
    }
}
