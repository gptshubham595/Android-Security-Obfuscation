package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3816b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f3817c = e(0);

    /* renamed from: d, reason: collision with root package name */
    private static final long f3818d = e(9187343241974906880L);

    /* renamed from: e, reason: collision with root package name */
    private static final long f3819e = e(9205357640488583168L);

    /* renamed from: a, reason: collision with root package name */
    private final long f3820a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return f.f3818d;
        }

        public final long b() {
            return f.f3819e;
        }

        public final long c() {
            return f.f3817c;
        }

        private a() {
        }
    }

    private /* synthetic */ f(long j5) {
        this.f3820a = j5;
    }

    public static final /* synthetic */ f d(long j5) {
        return new f(j5);
    }

    public static final long f(long j5, float f5, float f6) {
        return e((Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L));
    }

    public static /* synthetic */ long g(long j5, float f5, float f6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            f5 = Float.intBitsToFloat((int) (j5 >> 32));
        }
        if ((i5 & 2) != 0) {
            f6 = Float.intBitsToFloat((int) (4294967295L & j5));
        }
        return f(j5, f5, f6);
    }

    public static boolean h(long j5, Object obj) {
        return (obj instanceof f) && j5 == ((f) obj).o();
    }

    public static final boolean i(long j5, long j6) {
        return j5 == j6;
    }

    public static final float j(long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        return (fIntBitsToFloat * fIntBitsToFloat) + (fIntBitsToFloat2 * fIntBitsToFloat2);
    }

    public static int k(long j5) {
        return Long.hashCode(j5);
    }

    public static final long l(long j5, long j6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) - Float.intBitsToFloat((int) (j6 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) - Float.intBitsToFloat((int) (j6 & 4294967295L));
        return e((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
    }

    public static final long m(long j5, long j6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) + Float.intBitsToFloat((int) (j6 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) + Float.intBitsToFloat((int) (j6 & 4294967295L));
        return e((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
    }

    public static String n(long j5) {
        if ((9223372034707292159L & j5) == 9205357640488583168L) {
            return "Offset.Unspecified";
        }
        return "Offset(" + c.a(Float.intBitsToFloat((int) (j5 >> 32)), 1) + ", " + c.a(Float.intBitsToFloat((int) (j5 & 4294967295L)), 1) + ')';
    }

    public boolean equals(Object obj) {
        return h(this.f3820a, obj);
    }

    public int hashCode() {
        return k(this.f3820a);
    }

    public final /* synthetic */ long o() {
        return this.f3820a;
    }

    public String toString() {
        return n(this.f3820a);
    }

    public static long e(long j5) {
        return j5;
    }
}
