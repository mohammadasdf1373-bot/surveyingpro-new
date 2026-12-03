package com.aliyun.mbaas.oss.model;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class UploadRecorder implements Serializable {
    private static final long serialVersionUID = 5596030688002716705L;
    private int currentBlock;
    private long lastModify;
    private long offset;
    private String uploadId;
    private ArrayList<UploadPart> uploadParts;

    /* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
    public class UploadPart implements Serializable {
        private static final long serialVersionUID = -4327817354032990900L;
        private String etag;
        private int partNum;

        public UploadPart(int i10, String str) {
            setPartNum(i10);
            setEtag(str);
        }

        public String getEtag() {
            return this.etag;
        }

        public int getPartNum() {
            return this.partNum;
        }

        public void setEtag(String str) {
            this.etag = str;
        }

        public void setPartNum(int i10) {
            this.partNum = i10;
        }
    }

    public UploadRecorder() {
        setUploadParts(new ArrayList<>());
    }

    public int getCurrentBlock() {
        return this.currentBlock;
    }

    public long getLastModify() {
        return this.lastModify;
    }

    public long getOffset() {
        return this.offset;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public ArrayList<UploadPart> getUploadParts() {
        return this.uploadParts;
    }

    public void setCurrentBlock(int i10) {
        this.currentBlock = i10;
    }

    public void setLastModify(long j10) {
        this.lastModify = j10;
    }

    public void setOffset(long j10) {
        this.offset = j10;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public void setUploadParts(ArrayList<UploadPart> arrayList) {
        this.uploadParts = arrayList;
    }
}
