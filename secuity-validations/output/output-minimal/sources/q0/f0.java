package q0;

import java.util.Arrays;
import p0.z0;
import q0.f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f0 extends q0.c {

    /* renamed from: t, reason: collision with root package name */
    public static final a f4168t = new a(null);

    /* renamed from: u, reason: collision with root package name */
    private static final n f4169u = new n() { // from class: q0.u
        @Override // q0.n
        public final double a(double d5) {
            return f0.p(d5);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private final i0 f4170e;

    /* renamed from: f, reason: collision with root package name */
    private final float f4171f;

    /* renamed from: g, reason: collision with root package name */
    private final float f4172g;

    /* renamed from: h, reason: collision with root package name */
    private final g0 f4173h;

    /* renamed from: i, reason: collision with root package name */
    private final float[] f4174i;

    /* renamed from: j, reason: collision with root package name */
    private final float[] f4175j;

    /* renamed from: k, reason: collision with root package name */
    private final float[] f4176k;

    /* renamed from: l, reason: collision with root package name */
    private final n f4177l;

    /* renamed from: m, reason: collision with root package name */
    private final u3.l f4178m;

    /* renamed from: n, reason: collision with root package name */
    private final n f4179n;

    /* renamed from: o, reason: collision with root package name */
    private final n f4180o;

    /* renamed from: p, reason: collision with root package name */
    private final u3.l f4181p;

    /* renamed from: q, reason: collision with root package name */
    private final n f4182q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f4183r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f4184s;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double A(g0 g0Var, double d5) {
            return d.o(d5, g0Var.a(), g0Var.b(), g0Var.c(), g0Var.d(), g0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double B(g0 g0Var, double d5) {
            return d.p(d5, g0Var.a(), g0Var.b(), g0Var.c(), g0Var.d(), g0Var.e(), g0Var.f(), g0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean C(float[] fArr, i0 i0Var, n nVar, n nVar2, float f5, float f6, int i5) {
            if (i5 == 0) {
                return true;
            }
            k kVar = k.f4196a;
            if (!d.g(fArr, kVar.r()) || !d.f(i0Var, o.f4233a.e()) || f5 != 0.0f || f6 != 1.0f) {
                return false;
            }
            f0 f0VarQ = kVar.q();
            for (double d5 = 0.0d; d5 <= 1.0d; d5 += 0.00392156862745098d) {
                if (!p(d5, nVar, f0VarQ.z()) || !p(d5, nVar2, f0VarQ.w())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean D(float[] fArr, float f5, float f6) {
            float fO = o(fArr);
            k kVar = k.f4196a;
            if (fO / o(kVar.o()) <= 0.9f || !r(fArr, kVar.r())) {
                return f5 < 0.0f && f6 > 1.0f;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] E(float[] fArr) {
            float[] fArr2 = new float[6];
            if (fArr.length != 9) {
                j3.k.h(fArr, fArr2, 0, 0, 6, 6, null);
                return fArr2;
            }
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr2[0] = f5 / f7;
            fArr2[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr2[2] = f8 / f10;
            fArr2[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr2[4] = f11 / f13;
            fArr2[5] = f12 / f13;
            return fArr2;
        }

        private final float o(float[] fArr) {
            if (fArr.length < 6) {
                return 0.0f;
            }
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = fArr[2];
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = fArr[5];
            float f11 = ((((((f5 * f8) + (f6 * f9)) + (f7 * f10)) - (f8 * f9)) - (f6 * f7)) - (f5 * f10)) * 0.5f;
            return f11 < 0.0f ? -f11 : f11;
        }

        private final boolean p(double d5, n nVar, n nVar2) {
            return Math.abs(nVar.a(d5) - nVar2.a(d5)) <= 0.001d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] q(float[] fArr, i0 i0Var) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = fArr[2];
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = fArr[5];
            float fA = i0Var.a();
            float fB = i0Var.b();
            float f11 = 1;
            float f12 = (f11 - f5) / f6;
            float f13 = (f11 - f7) / f8;
            float f14 = (f11 - f9) / f10;
            float f15 = (f11 - fA) / fB;
            float f16 = f5 / f6;
            float f17 = (f7 / f8) - f16;
            float f18 = (fA / fB) - f16;
            float f19 = f13 - f12;
            float f20 = (f9 / f10) - f16;
            float f21 = (((f15 - f12) * f17) - (f18 * f19)) / (((f14 - f12) * f17) - (f19 * f20));
            float f22 = (f18 - (f20 * f21)) / f17;
            float f23 = (1.0f - f22) - f21;
            float f24 = f23 / f6;
            float f25 = f22 / f8;
            float f26 = f21 / f10;
            return new float[]{f24 * f5, f23, f24 * ((1.0f - f5) - f6), f25 * f7, f22, f25 * ((1.0f - f7) - f8), f26 * f9, f21, f26 * ((1.0f - f9) - f10)};
        }

        private final boolean r(float[] fArr, float[] fArr2) {
            float f5 = fArr[0];
            float f6 = fArr2[0];
            float f7 = fArr[1];
            float f8 = fArr2[1];
            float f9 = fArr[2];
            float f10 = fArr2[2];
            float f11 = fArr[3];
            float f12 = fArr2[3];
            float f13 = fArr[4];
            float f14 = fArr2[4];
            float f15 = fArr[5];
            float f16 = fArr2[5];
            float[] fArr3 = {f5 - f6, f7 - f8, f9 - f10, f11 - f12, f13 - f14, f15 - f16};
            float f17 = fArr3[0];
            float f18 = fArr3[1];
            if (((f8 - f16) * f17) - ((f6 - f14) * f18) >= 0.0f && ((f6 - f10) * f18) - ((f8 - f12) * f17) >= 0.0f) {
                float f19 = fArr3[2];
                float f20 = fArr3[3];
                if (((f12 - f8) * f19) - ((f10 - f6) * f20) >= 0.0f && ((f10 - f14) * f20) - ((f12 - f16) * f19) >= 0.0f) {
                    float f21 = fArr3[4];
                    float f22 = fArr3[5];
                    if (((f16 - f12) * f21) - ((f14 - f10) * f22) >= 0.0f && ((f14 - f6) * f22) - ((f16 - f8) * f21) >= 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n s(final g0 g0Var) {
            return g0Var.h() ? new n() { // from class: q0.x
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.t(g0Var, d5);
                }
            } : g0Var.i() ? new n() { // from class: q0.y
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.u(g0Var, d5);
                }
            } : (g0Var.e() == 0.0d && g0Var.f() == 0.0d) ? new n() { // from class: q0.z
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.v(g0Var, d5);
                }
            } : new n() { // from class: q0.a0
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.w(g0Var, d5);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double t(g0 g0Var, double d5) {
            return k.f4196a.t(g0Var, d5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double u(g0 g0Var, double d5) {
            return k.f4196a.v(g0Var, d5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double v(g0 g0Var, double d5) {
            return d.q(d5, g0Var.a(), g0Var.b(), g0Var.c(), g0Var.d(), g0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double w(g0 g0Var, double d5) {
            return d.r(d5, g0Var.a(), g0Var.b(), g0Var.c(), g0Var.d(), g0Var.e(), g0Var.f(), g0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n x(final g0 g0Var) {
            return g0Var.h() ? new n() { // from class: q0.b0
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.y(g0Var, d5);
                }
            } : g0Var.i() ? new n() { // from class: q0.c0
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.z(g0Var, d5);
                }
            } : (g0Var.e() == 0.0d && g0Var.f() == 0.0d) ? new n() { // from class: q0.d0
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.A(g0Var, d5);
                }
            } : new n() { // from class: q0.e0
                @Override // q0.n
                public final double a(double d5) {
                    return f0.a.B(g0Var, d5);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double y(g0 g0Var, double d5) {
            return k.f4196a.u(g0Var, d5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double z(g0 g0Var, double d5) {
            return k.f4196a.w(g0Var, d5);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {
        b() {
            super(1);
        }

        public final Double c(double d5) {
            return Double.valueOf(f0.this.w().a(y3.g.j(d5, f0.this.f4171f, f0.this.f4172g)));
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            return c(((Number) obj).doubleValue());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.l {
        c() {
            super(1);
        }

        public final Double c(double d5) {
            return Double.valueOf(y3.g.j(f0.this.z().a(d5), f0.this.f4171f, f0.this.f4172g));
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            return c(((Number) obj).doubleValue());
        }
    }

    public f0(String str, float[] fArr, i0 i0Var, float[] fArr2, n nVar, n nVar2, float f5, float f6, g0 g0Var, int i5) {
        super(str, q0.b.f4155a.b(), i5, null);
        this.f4170e = i0Var;
        this.f4171f = f5;
        this.f4172g = f6;
        this.f4173h = g0Var;
        this.f4177l = nVar;
        this.f4178m = new c();
        this.f4179n = new n() { // from class: q0.s
            @Override // q0.n
            public final double a(double d5) {
                return f0.C(this.f4255a, d5);
            }
        };
        this.f4180o = nVar2;
        this.f4181p = new b();
        this.f4182q = new n() { // from class: q0.t
            @Override // q0.n
            public final double a(double d5) {
                return f0.u(this.f4256a, d5);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f5 >= f6) {
            throw new IllegalArgumentException("Invalid range: min=" + f5 + ", max=" + f6 + "; min must be strictly < max");
        }
        a aVar = f4168t;
        float[] fArrE = aVar.E(fArr);
        this.f4174i = fArrE;
        if (fArr2 == null) {
            this.f4175j = aVar.q(fArrE, i0Var);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f4175j = fArr2;
        }
        this.f4176k = d.k(this.f4175j);
        this.f4183r = aVar.D(fArrE, f5, f6);
        this.f4184s = aVar.C(fArrE, i0Var, nVar, nVar2, f5, f6, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double C(f0 f0Var, double d5) {
        return y3.g.j(f0Var.f4177l.a(d5), f0Var.f4171f, f0Var.f4172g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double q(double d5, double d6) {
        if (d6 < 0.0d) {
            d6 = 0.0d;
        }
        return Math.pow(d6, 1.0d / d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double r(double d5, double d6) {
        if (d6 < 0.0d) {
            d6 = 0.0d;
        }
        return Math.pow(d6, d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double u(f0 f0Var, double d5) {
        return f0Var.f4180o.a(y3.g.j(d5, f0Var.f4171f, f0Var.f4172g));
    }

    public final float[] A() {
        return this.f4175j;
    }

    public final i0 B() {
        return this.f4170e;
    }

    @Override // q0.c
    public float c(int i5) {
        return this.f4172g;
    }

    @Override // q0.c
    public float d(int i5) {
        return this.f4171f;
    }

    @Override // q0.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (Float.compare(f0Var.f4171f, this.f4171f) != 0 || Float.compare(f0Var.f4172g, this.f4172g) != 0 || !v3.n.a(this.f4170e, f0Var.f4170e) || !Arrays.equals(this.f4174i, f0Var.f4174i)) {
            return false;
        }
        g0 g0Var = this.f4173h;
        if (g0Var != null) {
            return v3.n.a(g0Var, f0Var.f4173h);
        }
        if (f0Var.f4173h == null) {
            return true;
        }
        if (v3.n.a(this.f4177l, f0Var.f4177l)) {
            return v3.n.a(this.f4180o, f0Var.f4180o);
        }
        return false;
    }

    @Override // q0.c
    public boolean g() {
        return this.f4184s;
    }

    @Override // q0.c
    public long h(float f5, float f6, float f7) {
        float fA = (float) this.f4182q.a(f5);
        float fA2 = (float) this.f4182q.a(f6);
        float fA3 = (float) this.f4182q.a(f7);
        float[] fArr = this.f4175j;
        if (fArr.length < 9) {
            return 0L;
        }
        float f8 = (fArr[0] * fA) + (fArr[3] * fA2) + (fArr[6] * fA3);
        float f9 = (fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3);
        return (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L);
    }

    @Override // q0.c
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.f4170e.hashCode()) * 31) + Arrays.hashCode(this.f4174i)) * 31;
        float f5 = this.f4171f;
        int iFloatToIntBits = (iHashCode + (f5 == 0.0f ? 0 : Float.floatToIntBits(f5))) * 31;
        float f6 = this.f4172g;
        int iFloatToIntBits2 = (iFloatToIntBits + (f6 == 0.0f ? 0 : Float.floatToIntBits(f6))) * 31;
        g0 g0Var = this.f4173h;
        int iHashCode2 = iFloatToIntBits2 + (g0Var != null ? g0Var.hashCode() : 0);
        return this.f4173h == null ? (((iHashCode2 * 31) + this.f4177l.hashCode()) * 31) + this.f4180o.hashCode() : iHashCode2;
    }

    @Override // q0.c
    public float i(float f5, float f6, float f7) {
        float fA = (float) this.f4182q.a(f5);
        float fA2 = (float) this.f4182q.a(f6);
        float fA3 = (float) this.f4182q.a(f7);
        float[] fArr = this.f4175j;
        return (fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3);
    }

    @Override // q0.c
    public long j(float f5, float f6, float f7, float f8, q0.c cVar) {
        float[] fArr = this.f4176k;
        return z0.a((float) this.f4179n.a((fArr[0] * f5) + (fArr[3] * f6) + (fArr[6] * f7)), (float) this.f4179n.a((fArr[1] * f5) + (fArr[4] * f6) + (fArr[7] * f7)), (float) this.f4179n.a((fArr[2] * f5) + (fArr[5] * f6) + (fArr[8] * f7)), f8, cVar);
    }

    public final n v() {
        return this.f4182q;
    }

    public final n w() {
        return this.f4180o;
    }

    public final float[] x() {
        return this.f4176k;
    }

    public final n y() {
        return this.f4179n;
    }

    public final n z() {
        return this.f4177l;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(String str, float[] fArr, i0 i0Var, g0 g0Var, int i5) {
        a aVar = f4168t;
        this(str, fArr, i0Var, null, aVar.x(g0Var), aVar.s(g0Var), 0.0f, 1.0f, g0Var, i5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(String str, float[] fArr, i0 i0Var, final double d5, float f5, float f6, int i5) {
        n nVar;
        n nVar2;
        if (d5 == 1.0d) {
            nVar = f4169u;
        } else {
            nVar = new n() { // from class: q0.v
                @Override // q0.n
                public final double a(double d6) {
                    return f0.q(d5, d6);
                }
            };
        }
        n nVar3 = nVar;
        if (d5 == 1.0d) {
            nVar2 = f4169u;
        } else {
            nVar2 = new n() { // from class: q0.w
                @Override // q0.n
                public final double a(double d6) {
                    return f0.r(d5, d6);
                }
            };
        }
        this(str, fArr, i0Var, null, nVar3, nVar2, f5, f6, new g0(d5, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i5);
    }

    public f0(f0 f0Var, float[] fArr, i0 i0Var) {
        this(f0Var.f(), f0Var.f4174i, i0Var, fArr, f0Var.f4177l, f0Var.f4180o, f0Var.f4171f, f0Var.f4172g, f0Var.f4173h, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double p(double d5) {
        return d5;
    }
}
