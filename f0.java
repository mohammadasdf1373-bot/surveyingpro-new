package a4;

import android.graphics.RectF;
import net.asfun.jangod.base.Constants;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f125d;

    f0(float f10, float f11, float f12, float f13) {
        this.f122a = f10;
        this.f123b = f11;
        this.f124c = f12;
        this.f125d = f13;
    }

    static f0 a(float f10, float f11, float f12, float f13) {
        return new f0(f10, f11, f12 - f10, f13 - f11);
    }

    float b() {
        return this.f122a + this.f124c;
    }

    float c() {
        return this.f123b + this.f125d;
    }

    RectF d() {
        return new RectF(this.f122a, this.f123b, b(), c());
    }

    void e(f0 f0Var) {
        float f10 = f0Var.f122a;
        if (f10 < this.f122a) {
            this.f122a = f10;
        }
        float f11 = f0Var.f123b;
        if (f11 < this.f123b) {
            this.f123b = f11;
        }
        if (f0Var.b() > b()) {
            this.f124c = f0Var.b() - this.f122a;
        }
        if (f0Var.c() > c()) {
            this.f125d = f0Var.c() - this.f123b;
        }
    }

    public String toString() {
        return "[" + this.f122a + Constants.STR_SPACE + this.f123b + Constants.STR_SPACE + this.f124c + Constants.STR_SPACE + this.f125d + "]";
    }

    f0(f0 f0Var) {
        this.f122a = f0Var.f122a;
        this.f123b = f0Var.f123b;
        this.f124c = f0Var.f124c;
        this.f125d = f0Var.f125d;
    }
}
