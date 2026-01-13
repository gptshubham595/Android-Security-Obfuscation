package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final a f3821e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final g f3822f = new g(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    private final float f3823a;

    /* renamed from: b, reason: collision with root package name */
    private final float f3824b;

    /* renamed from: c, reason: collision with root package name */
    private final float f3825c;

    /* renamed from: d, reason: collision with root package name */
    private final float f3826d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final g a() {
            return g.f3822f;
        }

        private a() {
        }
    }

    public g(float f5, float f6, float f7, float f8) {
        this.f3823a = f5;
        this.f3824b = f6;
        this.f3825c = f7;
        this.f3826d = f8;
    }

    public final boolean b(long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        return (fIntBitsToFloat >= this.f3823a) & (fIntBitsToFloat < this.f3825c) & (fIntBitsToFloat2 >= this.f3824b) & (fIntBitsToFloat2 < this.f3826d);
    }

    public final float c() {
        return this.f3826d;
    }

    public final long d() {
        float f5 = this.f3823a + ((f() - e()) / 2.0f);
        float fC = this.f3824b + ((c() - h()) / 2.0f);
        return f.e((Float.floatToRawIntBits(fC) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
    }

    public final float e() {
        return this.f3823a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f3823a, gVar.f3823a) == 0 && Float.compare(this.f3824b, gVar.f3824b) == 0 && Float.compare(this.f3825c, gVar.f3825c) == 0 && Float.compare(this.f3826d, gVar.f3826d) == 0;
    }

    public final float f() {
        return this.f3825c;
    }

    public final long g() {
        float f5 = f() - e();
        float fC = c() - h();
        return k.d((Float.floatToRawIntBits(fC) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
    }

    public final float h() {
        return this.f3824b;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f3823a) * 31) + Float.hashCode(this.f3824b)) * 31) + Float.hashCode(this.f3825c)) * 31) + Float.hashCode(this.f3826d);
    }

    public final g i(float f5, float f6, float f7, float f8) {
        return new g(Math.max(this.f3823a, f5), Math.max(this.f3824b, f6), Math.min(this.f3825c, f7), Math.min(this.f3826d, f8));
    }

    public final g j(g gVar) {
        return new g(Math.max(this.f3823a, gVar.f3823a), Math.max(this.f3824b, gVar.f3824b), Math.min(this.f3825c, gVar.f3825c), Math.min(this.f3826d, gVar.f3826d));
    }

    public final boolean k() {
        return (this.f3823a >= this.f3825c) | (this.f3824b >= this.f3826d);
    }

    public final boolean l(g gVar) {
        return (this.f3823a < gVar.f3825c) & (gVar.f3823a < this.f3825c) & (this.f3824b < gVar.f3826d) & (gVar.f3824b < this.f3826d);
    }

    public final g m(float f5, float f6) {
        return new g(this.f3823a + f5, this.f3824b + f6, this.f3825c + f5, this.f3826d + f6);
    }

    public final g n(long j5) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        return new g(this.f3823a + Float.intBitsToFloat(i5), this.f3824b + Float.intBitsToFloat(i6), this.f3825c + Float.intBitsToFloat(i5), this.f3826d + Float.intBitsToFloat(i6));
    }

    public String toString() {
        return "Rect.fromLTRB(" + c.a(this.f3823a, 1) + ", " + c.a(this.f3824b, 1) + ", " + c.a(this.f3825c, 1) + ", " + c.a(this.f3826d, 1) + ')';
    }
}
