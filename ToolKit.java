package com.aliyun.mbaas.tools;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class ToolKit {
    private static final int BUFFER_SIZE = 2048;

    public static byte[] calMd5sum(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    public static String calMd5sumString(byte[] bArr) {
        return getMd5StrFromBytes(calMd5sum(bArr));
    }

    public static void checkFileCanReadArg(String str) {
        File file = new File(str);
        if (!file.exists()) {
            throw new IllegalArgumentException("File not exist. ");
        }
        if (file.isDirectory()) {
            throw new IllegalArgumentException("File is directory. ");
        }
        if (!file.canRead()) {
            throw new IllegalArgumentException("File can not read. ");
        }
    }

    public static void checkFileCanWriteArg(String str) {
        File file = new File(str);
        if (file.exists() && (file.isDirectory() || !file.canWrite())) {
            throw new IllegalArgumentException(str + " can not write. ");
        }
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            throw new IllegalArgumentException(parentFile + " not exist. ");
        }
        if (parentFile.canWrite()) {
            return;
        }
        throw new IllegalArgumentException(str + " can not write. ");
    }

    public static void checkNotEmptyStringArg(String str, String str2) {
        if (isEmptyString(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void checkNotNullArg(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void checkNotNullPointer(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static byte[] getBytesFromIS(InputStream inputStream) throws IOException {
        if (inputStream instanceof ByteArrayInputStream) {
            int iAvailable = inputStream.available();
            byte[] bArr = new byte[iAvailable];
            inputStream.read(bArr, 0, iAvailable);
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[2048];
        while (true) {
            int i10 = inputStream.read(bArr2, 0, 2048);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr2, 0, i10);
        }
    }

    public static Date getDateFromString(String str, String str2) {
        return new SimpleDateFormat(str, Locale.ENGLISH).parse(str2);
    }

    public static String getGMTDate() {
        return getGMTDate(new Date());
    }

    public static Date getGMTDateFromString(String str) {
        return getDateFromString("E, dd MMM yyyy HH:mm:ss 'GMT'", str);
    }

    public static String getHmacSha1Signature(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(secretKeySpec);
        return new String(Base64.encode(mac.doFinal(str.getBytes()), 0));
    }

    public static String getMd5StrFromBytes(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b10)));
        }
        return sb2.toString();
    }

    public static int getToFileFromIS(InputStream inputStream, String str) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        byte[] bArr = new byte[2048];
        int i10 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (-1 == i11) {
                fileOutputStream.close();
                return i10;
            }
            fileOutputStream.write(bArr, 0, i11);
            i10 += i11;
        }
    }

    public static boolean isEmptyString(String str) {
        return str == null || str.equals("");
    }

    public static String readFully(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[2048];
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return sb2.toString();
            }
            sb2.append(new String(bArr, 0, i10));
        }
    }

    public static int readFullyToBuffer(byte[] bArr, int i10, InputStream inputStream) throws IOException {
        int iMin = Math.min(bArr.length, i10);
        int i11 = 0;
        while (iMin > 0) {
            int i12 = inputStream.read(bArr, i11, iMin);
            if (i12 == -1) {
                break;
            }
            i11 += i12;
            iMin -= i12;
        }
        return i11;
    }

    public static String getGMTDate(Date date) {
        if (date == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss 'GMT'", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(date);
    }

    public static String getGMTDate(long j10) {
        return getGMTDate(new Date(j10 * 1000));
    }
}
