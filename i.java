package androidx.profileinstaller;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
enum i {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2973b;

    i(long j10) {
        this.f2973b = j10;
    }

    public long b() {
        return this.f2973b;
    }
}
