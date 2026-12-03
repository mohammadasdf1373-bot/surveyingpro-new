package a4;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class a1 implements b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f50d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f47a = new byte[8];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f49c = new float[16];

    a1() {
    }

    private void f(byte b10) {
        int i10 = this.f48b;
        byte[] bArr = this.f47a;
        if (i10 == bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f47a = bArr2;
        }
        byte[] bArr3 = this.f47a;
        int i11 = this.f48b;
        this.f48b = i11 + 1;
        bArr3[i11] = b10;
    }

    private void g(int i10) {
        float[] fArr = this.f49c;
        if (fArr.length < this.f50d + i10) {
            float[] fArr2 = new float[fArr.length * 2];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.f49c = fArr2;
        }
    }

    @Override // a4.b1
    public void a(float f10, float f11, float f12, float f13) {
        f((byte) 3);
        g(4);
        float[] fArr = this.f49c;
        int i10 = this.f50d;
        int i11 = i10 + 1;
        this.f50d = i11;
        fArr[i10] = f10;
        int i12 = i10 + 2;
        this.f50d = i12;
        fArr[i11] = f11;
        int i13 = i10 + 3;
        this.f50d = i13;
        fArr[i12] = f12;
        this.f50d = i10 + 4;
        fArr[i13] = f13;
    }

    @Override // a4.b1
    public void b(float f10, float f11) {
        f((byte) 0);
        g(2);
        float[] fArr = this.f49c;
        int i10 = this.f50d;
        int i11 = i10 + 1;
        this.f50d = i11;
        fArr[i10] = f10;
        this.f50d = i10 + 2;
        fArr[i11] = f11;
    }

    @Override // a4.b1
    public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
        f((byte) 2);
        g(6);
        float[] fArr = this.f49c;
        int i10 = this.f50d;
        int i11 = i10 + 1;
        this.f50d = i11;
        fArr[i10] = f10;
        int i12 = i10 + 2;
        this.f50d = i12;
        fArr[i11] = f11;
        int i13 = i10 + 3;
        this.f50d = i13;
        fArr[i12] = f12;
        int i14 = i10 + 4;
        this.f50d = i14;
        fArr[i13] = f13;
        int i15 = i10 + 5;
        this.f50d = i15;
        fArr[i14] = f14;
        this.f50d = i10 + 6;
        fArr[i15] = f15;
    }

    @Override // a4.b1
    public void close() {
        f((byte) 8);
    }

    @Override // a4.b1
    public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
        g(5);
        float[] fArr = this.f49c;
        int i10 = this.f50d;
        int i11 = i10 + 1;
        this.f50d = i11;
        fArr[i10] = f10;
        int i12 = i10 + 2;
        this.f50d = i12;
        fArr[i11] = f11;
        int i13 = i10 + 3;
        this.f50d = i13;
        fArr[i12] = f12;
        int i14 = i10 + 4;
        this.f50d = i14;
        fArr[i13] = f13;
        this.f50d = i10 + 5;
        fArr[i14] = f14;
    }

    @Override // a4.b1
    public void e(float f10, float f11) {
        f((byte) 1);
        g(2);
        float[] fArr = this.f49c;
        int i10 = this.f50d;
        int i11 = i10 + 1;
        this.f50d = i11;
        fArr[i10] = f10;
        this.f50d = i10 + 2;
        fArr[i11] = f11;
    }

    void h(b1 b1Var) {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f48b; i11++) {
            byte b10 = this.f47a[i11];
            if (b10 == 0) {
                float[] fArr = this.f49c;
                int i12 = i10 + 1;
                float f10 = fArr[i10];
                i10 += 2;
                b1Var.b(f10, fArr[i12]);
            } else if (b10 == 1) {
                float[] fArr2 = this.f49c;
                int i13 = i10 + 1;
                float f11 = fArr2[i10];
                i10 += 2;
                b1Var.e(f11, fArr2[i13]);
            } else if (b10 == 2) {
                float[] fArr3 = this.f49c;
                b1Var.c(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3], fArr3[i10 + 4], fArr3[i10 + 5]);
                i10 += 6;
            } else if (b10 == 3) {
                float[] fArr4 = this.f49c;
                float f12 = fArr4[i10];
                float f13 = fArr4[i10 + 1];
                int i14 = i10 + 3;
                float f14 = fArr4[i10 + 2];
                i10 += 4;
                b1Var.a(f12, f13, f14, fArr4[i14]);
            } else if (b10 != 8) {
                boolean z10 = (b10 & 2) != 0;
                boolean z11 = (b10 & 1) != 0;
                float[] fArr5 = this.f49c;
                b1Var.d(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], z10, z11, fArr5[i10 + 3], fArr5[i10 + 4]);
                i10 += 5;
            } else {
                b1Var.close();
            }
        }
    }

    boolean i() {
        return this.f48b == 0;
    }
}
