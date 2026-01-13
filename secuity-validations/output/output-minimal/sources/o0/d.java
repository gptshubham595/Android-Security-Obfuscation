package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private float f3812a;

    /* renamed from: b, reason: collision with root package name */
    private float f3813b;

    /* renamed from: c, reason: collision with root package name */
    private float f3814c;

    /* renamed from: d, reason: collision with root package name */
    private float f3815d;

    public d(float f5, float f6, float f7, float f8) {
        this.f3812a = f5;
        this.f3813b = f6;
        this.f3814c = f7;
        this.f3815d = f8;
    }

    public final float a() {
        return this.f3815d;
    }

    public final float b() {
        return this.f3812a;
    }

    public final float c() {
        return this.f3814c;
    }

    public final float d() {
        return this.f3813b;
    }

    public final void e(float f5, float f6, float f7, float f8) {
        this.f3812a = Math.max(f5, this.f3812a);
        this.f3813b = Math.max(f6, this.f3813b);
        this.f3814c = Math.min(f7, this.f3814c);
        this.f3815d = Math.min(f8, this.f3815d);
    }

    public final boolean f() {
        return (this.f3812a >= this.f3814c) | (this.f3813b >= this.f3815d);
    }

    public final void g(float f5, float f6, float f7, float f8) {
        this.f3812a = f5;
        this.f3813b = f6;
        this.f3814c = f7;
        this.f3815d = f8;
    }

    public final void h(float f5) {
        this.f3815d = f5;
    }

    public final void i(float f5) {
        this.f3812a = f5;
    }

    public final void j(float f5) {
        this.f3814c = f5;
    }

    public final void k(float f5) {
        this.f3813b = f5;
    }

    public final void l(float f5, float f6) {
        this.f3812a += f5;
        this.f3813b += f6;
        this.f3814c += f5;
        this.f3815d += f6;
    }

    public final void m(long j5) {
        l(Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)));
    }

    public String toString() {
        return "MutableRect(" + c.a(this.f3812a, 1) + ", " + c.a(this.f3813b, 1) + ", " + c.a(this.f3814c, 1) + ", " + c.a(this.f3815d, 1) + ')';
    }
}
