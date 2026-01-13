package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: i, reason: collision with root package name */
    public static final a f3827i = new a(null);

    /* renamed from: j, reason: collision with root package name */
    private static final i f3828j = j.c(0.0f, 0.0f, 0.0f, 0.0f, o0.a.f3810a.a());

    /* renamed from: a, reason: collision with root package name */
    private final float f3829a;

    /* renamed from: b, reason: collision with root package name */
    private final float f3830b;

    /* renamed from: c, reason: collision with root package name */
    private final float f3831c;

    /* renamed from: d, reason: collision with root package name */
    private final float f3832d;

    /* renamed from: e, reason: collision with root package name */
    private final long f3833e;

    /* renamed from: f, reason: collision with root package name */
    private final long f3834f;

    /* renamed from: g, reason: collision with root package name */
    private final long f3835g;

    /* renamed from: h, reason: collision with root package name */
    private final long f3836h;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ i(float f5, float f6, float f7, float f8, long j5, long j6, long j7, long j8, v3.h hVar) {
        this(f5, f6, f7, f8, j5, j6, j7, j8);
    }

    public final float a() {
        return this.f3832d;
    }

    public final long b() {
        return this.f3836h;
    }

    public final long c() {
        return this.f3835g;
    }

    public final float d() {
        return this.f3832d - this.f3830b;
    }

    public final float e() {
        return this.f3829a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f3829a, iVar.f3829a) == 0 && Float.compare(this.f3830b, iVar.f3830b) == 0 && Float.compare(this.f3831c, iVar.f3831c) == 0 && Float.compare(this.f3832d, iVar.f3832d) == 0 && o0.a.c(this.f3833e, iVar.f3833e) && o0.a.c(this.f3834f, iVar.f3834f) && o0.a.c(this.f3835g, iVar.f3835g) && o0.a.c(this.f3836h, iVar.f3836h);
    }

    public final float f() {
        return this.f3831c;
    }

    public final float g() {
        return this.f3830b;
    }

    public final long h() {
        return this.f3833e;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.f3829a) * 31) + Float.hashCode(this.f3830b)) * 31) + Float.hashCode(this.f3831c)) * 31) + Float.hashCode(this.f3832d)) * 31) + o0.a.d(this.f3833e)) * 31) + o0.a.d(this.f3834f)) * 31) + o0.a.d(this.f3835g)) * 31) + o0.a.d(this.f3836h);
    }

    public final long i() {
        return this.f3834f;
    }

    public final float j() {
        return this.f3831c - this.f3829a;
    }

    public String toString() {
        long j5 = this.f3833e;
        long j6 = this.f3834f;
        long j7 = this.f3835g;
        long j8 = this.f3836h;
        String str = c.a(this.f3829a, 1) + ", " + c.a(this.f3830b, 1) + ", " + c.a(this.f3831c, 1) + ", " + c.a(this.f3832d, 1);
        if (!o0.a.c(j5, j6) || !o0.a.c(j6, j7) || !o0.a.c(j7, j8)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) o0.a.e(j5)) + ", topRight=" + ((Object) o0.a.e(j6)) + ", bottomRight=" + ((Object) o0.a.e(j7)) + ", bottomLeft=" + ((Object) o0.a.e(j8)) + ')';
        }
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        if (Float.intBitsToFloat(i5) == Float.intBitsToFloat(i6)) {
            return "RoundRect(rect=" + str + ", radius=" + c.a(Float.intBitsToFloat(i5), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + c.a(Float.intBitsToFloat(i5), 1) + ", y=" + c.a(Float.intBitsToFloat(i6), 1) + ')';
    }

    private i(float f5, float f6, float f7, float f8, long j5, long j6, long j7, long j8) {
        this.f3829a = f5;
        this.f3830b = f6;
        this.f3831c = f7;
        this.f3832d = f8;
        this.f3833e = j5;
        this.f3834f = j6;
        this.f3835g = j7;
        this.f3836h = j8;
    }
}
