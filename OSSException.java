package com.aliyun.mbaas.oss.model;

import net.asfun.jangod.base.Constants;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class OSSException extends Exception {
    private static final long serialVersionUID = 12345678;
    private ExceptionType eType;
    private Exception exception;
    private String objectKey;
    private OSSResponseInfo ossRespInfo;

    /* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
    public enum ExceptionType {
        LOCAL_EXCEPTION,
        OSS_EXCEPTION
    }

    public OSSException(String str, Exception exc) {
        this.objectKey = str;
        this.eType = ExceptionType.LOCAL_EXCEPTION;
        this.exception = exc;
    }

    public Exception getException() {
        return this.exception;
    }

    public ExceptionType getExceptionType() {
        return this.eType;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.eType == ExceptionType.LOCAL_EXCEPTION ? this.exception.getMessage() : super.getMessage();
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public OSSResponseInfo getOssRespInfo() {
        return this.ossRespInfo;
    }

    @Override // java.lang.Throwable
    public StackTraceElement[] getStackTrace() {
        return this.eType == ExceptionType.LOCAL_EXCEPTION ? this.exception.getStackTrace() : super.getStackTrace();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.eType == ExceptionType.LOCAL_EXCEPTION) {
            this.exception.printStackTrace();
        } else {
            super.printStackTrace();
        }
    }

    public void setException(Exception exc) {
        this.exception = exc;
    }

    public void setObjectKey(String str) {
        this.objectKey = str;
    }

    public void setOssRespInfo(OSSResponseInfo oSSResponseInfo) {
        this.ossRespInfo = oSSResponseInfo;
    }

    @Override // java.lang.Throwable
    public String toString() {
        ExceptionType exceptionType = this.eType;
        if (exceptionType == ExceptionType.LOCAL_EXCEPTION) {
            return "OSSException type: LOCAL_EXCEPTION \nobjectKey: " + this.objectKey + Constants.STR_NEW_LINE + "ExceptionMessage: " + this.exception.toString();
        }
        if (exceptionType != ExceptionType.OSS_EXCEPTION) {
            return "unknown type exception";
        }
        return "OSSException type: OSS_EXCEPTION \nstatusCode: " + this.ossRespInfo.getStatusCode() + Constants.STR_NEW_LINE + "objectKey: " + this.objectKey + Constants.STR_NEW_LINE + "requestId: " + this.ossRespInfo.getRequestId() + Constants.STR_NEW_LINE + "responseCode: " + this.ossRespInfo.getCode() + Constants.STR_NEW_LINE + "responseMessage: " + this.ossRespInfo.getMessage() + Constants.STR_NEW_LINE;
    }

    public OSSException(String str, OSSResponseInfo oSSResponseInfo) {
        this.objectKey = str;
        this.eType = ExceptionType.OSS_EXCEPTION;
        this.ossRespInfo = oSSResponseInfo;
    }
}
