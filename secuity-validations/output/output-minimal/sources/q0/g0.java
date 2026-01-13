package q0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final double f4187a;

    /* renamed from: b, reason: collision with root package name */
    private final double f4188b;

    /* renamed from: c, reason: collision with root package name */
    private final double f4189c;

    /* renamed from: d, reason: collision with root package name */
    private final double f4190d;

    /* renamed from: e, reason: collision with root package name */
    private final double f4191e;

    /* renamed from: f, reason: collision with root package name */
    private final double f4192f;

    /* renamed from: g, reason: collision with root package name */
    private final double f4193g;

    public g0(double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
        this.f4187a = d5;
        this.f4188b = d6;
        this.f4189c = d7;
        this.f4190d = d8;
        this.f4191e = d9;
        this.f4192f = d10;
        this.f4193g = d11;
        if (Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d9) || Double.isNaN(d10) || Double.isNaN(d11) || Double.isNaN(d5)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (h0.b(d5)) {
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

    public final double a() {
        return this.f4188b;
    }

    public final double b() {
        return this.f4189c;
    }

    public final double c() {
        return this.f4190d;
    }

    public final double d() {
        return this.f4191e;
    }

    public final double e() {
        return this.f4192f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Double.compare(this.f4187a, g0Var.f4187a) == 0 && Double.compare(this.f4188b, g0Var.f4188b) == 0 && Double.compare(this.f4189c, g0Var.f4189c) == 0 && Double.compare(this.f4190d, g0Var.f4190d) == 0 && Double.compare(this.f4191e, g0Var.f4191e) == 0 && Double.compare(this.f4192f, g0Var.f4192f) == 0 && Double.compare(this.f4193g, g0Var.f4193g) == 0;
    }

    public final double f() {
        return this.f4193g;
    }

    public final double g() {
        return this.f4187a;
    }

    public final boolean h() {
        return this.f4187a == -3.0d;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.f4187a) * 31) + Double.hashCode(this.f4188b)) * 31) + Double.hashCode(this.f4189c)) * 31) + Double.hashCode(this.f4190d)) * 31) + Double.hashCode(this.f4191e)) * 31) + Double.hashCode(this.f4192f)) * 31) + Double.hashCode(this.f4193g);
    }

    public final boolean i() {
        return this.f4187a == -2.0d;
    }

    public String toString() {
        return "TransferParameters(gamma=" + this.f4187a + ", a=" + this.f4188b + ", b=" + this.f4189c + ", c=" + this.f4190d + ", d=" + this.f4191e + ", e=" + this.f4192f + ", f=" + this.f4193g + ')';
    }

    public /* synthetic */ g0(double d5, double d6, double d7, double d8, double d9, double d10, double d11, int i5, v3.h hVar) {
        this(d5, d6, d7, d8, d9, (i5 & 32) != 0 ? 0.0d : d10, (i5 & 64) != 0 ? 0.0d : d11);
    }
}
