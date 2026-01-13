package k;

import p0.n0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private final float f3018a;

    /* renamed from: b, reason: collision with root package name */
    private final float f3019b;

    /* renamed from: c, reason: collision with root package name */
    private final float f3020c;

    /* renamed from: d, reason: collision with root package name */
    private final float f3021d;

    /* renamed from: e, reason: collision with root package name */
    private final float f3022e;

    /* renamed from: f, reason: collision with root package name */
    private final float f3023f;

    public a(float f5, float f6, float f7, float f8) {
        this.f3018a = f5;
        this.f3019b = f6;
        this.f3020c = f7;
        this.f3021d = f8;
        if (!((Float.isNaN(f5) || Float.isNaN(f6) || Float.isNaN(f7) || Float.isNaN(f8)) ? false : true)) {
            e.a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f5 + ", " + f6 + ", " + f7 + ", " + f8 + '.');
        }
        long jB = n0.b(0.0f, f6, f8, 1.0f, new float[5], 0);
        this.f3022e = Float.intBitsToFloat((int) (jB >> 32));
        this.f3023f = Float.intBitsToFloat((int) (jB & 4294967295L));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3018a == aVar.f3018a && this.f3019b == aVar.f3019b && this.f3020c == aVar.f3020c && this.f3021d == aVar.f3021d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f3018a) * 31) + Float.hashCode(this.f3019b)) * 31) + Float.hashCode(this.f3020c)) * 31) + Float.hashCode(this.f3021d);
    }

    public String toString() {
        return "CubicBezierEasing(a=" + this.f3018a + ", b=" + this.f3019b + ", c=" + this.f3020c + ", d=" + this.f3021d + ')';
    }
}
