package androidx.emoji2.text;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class e0 {
    static int a(CharSequence charSequence, int i10, int i11) {
        int length = charSequence.length();
        if (i10 < 0 || length < i10 || i11 < 0) {
            return -1;
        }
        while (true) {
            boolean z10 = false;
            while (i11 != 0) {
                i10--;
                if (i10 < 0) {
                    return z10 ? -1 : 0;
                }
                char cCharAt = charSequence.charAt(i10);
                if (z10) {
                    if (!Character.isHighSurrogate(cCharAt)) {
                        return -1;
                    }
                    i11--;
                } else if (!Character.isSurrogate(cCharAt)) {
                    i11--;
                } else {
                    if (Character.isHighSurrogate(cCharAt)) {
                        return -1;
                    }
                    z10 = true;
                }
            }
            return i10;
        }
    }

    static int b(CharSequence charSequence, int i10, int i11) {
        int length = charSequence.length();
        if (i10 < 0 || length < i10 || i11 < 0) {
            return -1;
        }
        while (true) {
            boolean z10 = false;
            while (i11 != 0) {
                if (i10 >= length) {
                    if (z10) {
                        return -1;
                    }
                    return length;
                }
                char cCharAt = charSequence.charAt(i10);
                if (z10) {
                    if (!Character.isLowSurrogate(cCharAt)) {
                        return -1;
                    }
                    i11--;
                    i10++;
                } else if (!Character.isSurrogate(cCharAt)) {
                    i11--;
                    i10++;
                } else {
                    if (Character.isLowSurrogate(cCharAt)) {
                        return -1;
                    }
                    i10++;
                    z10 = true;
                }
            }
            return i10;
        }
    }
}
