package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f3360a;

    static {
        int[] iArr = new int[v1.values().length];
        f3360a = iArr;
        try {
            iArr[v1.PREVENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f3360a[v1.PREVENT_WHEN_EMPTY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
