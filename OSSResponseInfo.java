package com.aliyun.mbaas.oss.model;

import org.w3c.dom.Document;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class OSSResponseInfo {
    private String code;
    private String hostId;
    private String message;
    private String requestId;
    private Document responseInfoDom;
    private int statusCode;

    public String getCode() {
        return this.code;
    }

    public String getHostId() {
        return this.hostId;
    }

    public String getMessage() {
        return this.message;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public Document getResponseInfoDom() {
        return this.responseInfoDom;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setHostId(String str) {
        this.hostId = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setResponseInfoDom(Document document) {
        this.responseInfoDom = document;
    }

    public void setStatusCode(int i10) {
        this.statusCode = i10;
    }
}
