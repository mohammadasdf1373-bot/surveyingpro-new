package com.aliyun.mbaas.oss.model;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class Range {
    private int begin;
    private int end;

    public Range(int i10, int i11) {
        setBegin(i10);
        this.end = i11;
    }

    public boolean checkIsValid() {
        int i10;
        int i11 = this.begin;
        return i11 >= 0 && (i10 = this.end) >= 0 && i11 <= i10;
    }

    public int getBegin() {
        return this.begin;
    }

    public int getEnd() {
        return this.end;
    }

    public void setBegin(int i10) {
        this.begin = i10;
    }

    public void setEnd(int i10) {
        this.end = i10;
    }

    public String toString() {
        return "bytes=" + String.valueOf(this.begin) + "-" + String.valueOf(this.end);
    }
}
