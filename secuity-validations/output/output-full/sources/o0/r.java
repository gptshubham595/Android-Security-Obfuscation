package o0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final double f2410a;

    /* renamed from: b, reason: collision with root package name */
    public final double f2411b;

    /* renamed from: c, reason: collision with root package name */
    public final double f2412c;

    /* renamed from: d, reason: collision with root package name */
    public final double f2413d;

    /* renamed from: e, reason: collision with root package name */
    public final double f2414e;

    /* renamed from: f, reason: collision with root package name */
    public final double f2415f;

    /* renamed from: g, reason: collision with root package name */
    public final double f2416g;

    public /* synthetic */ r(double d5, double d6, double d7, double d8, double d9) {
        this(d5, d6, d7, d8, d9, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.f2410a, rVar.f2410a) == 0 && Double.compare(this.f2411b, rVar.f2411b) == 0 && Double.compare(this.f2412c, rVar.f2412c) == 0 && Double.compare(this.f2413d, rVar.f2413d) == 0 && Double.compare(this.f2414e, rVar.f2414e) == 0 && Double.compare(this.f2415f, rVar.f2415f) == 0 && Double.compare(this.f2416g, rVar.f2416g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f2416g) + ((Double.hashCode(this.f2415f) + ((Double.hashCode(this.f2414e) + ((Double.hashCode(this.f2413d) + ((Double.hashCode(this.f2412c) + ((Double.hashCode(this.f2411b) + (Double.hashCode(this.f2410a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f2410a + ", a=" + this.f2411b + ", b=" + this.f2412c + ", c=" + this.f2413d + ", d=" + this.f2414e + ", e=" + this.f2415f + ", f=" + this.f2416g + ')';
    }

    public r(double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
        this.f2410a = d5;
        this.f2411b = d6;
        this.f2412c = d7;
        this.f2413d = d8;
        this.f2414e = d9;
        this.f2415f = d10;
        this.f2416g = d11;
        if (Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d9) || Double.isNaN(d10) || Double.isNaN(d11) || Double.isNaN(d5)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d5 == -2.0d || d5 == -3.0d) {
            return;
        }
        if (d9 < 0.0d || d9 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d9);
        }
        if (d9 == 0.0d && (d6 == 0.0d || d5 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d9 >= 1.0d && d8 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d6 == 0.0d || d5 == 0.0d) && d8 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d8 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d6 < 0.0d || d5 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
