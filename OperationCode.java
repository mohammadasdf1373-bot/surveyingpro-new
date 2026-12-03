package com.aliyun.mbaas.oss.model;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public enum OperationCode {
    GETBYTES("GETBYTES"),
    GETFILE("GETFILE"),
    SAVEBYTES("SAVEBYTES"),
    SAVEFILE("SAVEFILE"),
    COPY("COPY"),
    DELETE("DELETE"),
    META("META");

    private String operCode;

    OperationCode(String str) {
        this.operCode = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.operCode;
    }
}
