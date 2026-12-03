package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
final class ParcelFileDescriptorRewinder$InternalRewinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ParcelFileDescriptor f6322a;

    ParcelFileDescriptorRewinder$InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f6322a = parcelFileDescriptor;
    }

    ParcelFileDescriptor rewind() throws IOException {
        try {
            Os.lseek(this.f6322a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
            return this.f6322a;
        } catch (ErrnoException e10) {
            throw new IOException(e10);
        }
    }
}
