package ac;

import net.asfun.jangod.parse.ParserConstants;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f714c;

    static {
        t tVar = new t();
        f712a = tVar;
        f713b = new char[117];
        f714c = new byte[126];
        tVar.f();
        tVar.e();
    }

    private t() {
    }

    private final void a(char c10, char c11) {
        b(c10, c11);
    }

    private final void b(int i10, char c10) {
        if (c10 != 'u') {
            f713b[c10] = (char) i10;
        }
    }

    private final void c(char c10, byte b10) {
        d(c10, b10);
    }

    private final void d(int i10, byte b10) {
        f714c[i10] = b10;
    }

    private final void e() {
        for (int i10 = 0; i10 < 33; i10++) {
            d(i10, (byte) 127);
        }
        d(9, (byte) 3);
        d(10, (byte) 3);
        d(13, (byte) 3);
        d(32, (byte) 3);
        c(ParserConstants.CM, (byte) 4);
        c(ParserConstants.CL, (byte) 5);
        c('{', (byte) 6);
        c('}', (byte) 7);
        c('[', (byte) 8);
        c(']', (byte) 9);
        c(ParserConstants.DQ, (byte) 1);
        c('\\', (byte) 2);
    }

    private final void f() {
        for (int i10 = 0; i10 < 32; i10++) {
            b(i10, 'u');
        }
        b(8, 'b');
        b(9, 't');
        b(10, 'n');
        b(12, 'f');
        b(13, 'r');
        a('/', '/');
        a(ParserConstants.DQ, ParserConstants.DQ);
        a('\\', '\\');
    }
}
