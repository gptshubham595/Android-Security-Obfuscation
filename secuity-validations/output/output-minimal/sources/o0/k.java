package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3837b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f3838c = d(0);

    /* renamed from: d, reason: collision with root package name */
    private static final long f3839d = d(9205357640488583168L);

    /* renamed from: a, reason: collision with root package name */
    private final long f3840a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return k.f3839d;
        }

        public final long b() {
            return k.f3838c;
        }

        private a() {
        }
    }

    private /* synthetic */ k(long j5) {
        this.f3840a = j5;
    }

    public static final /* synthetic */ k c(long j5) {
        return new k(j5);
    }

    public static boolean e(long j5, Object obj) {
        return (obj instanceof k) && j5 == ((k) obj).k();
    }

    public static final boolean f(long j5, long j6) {
        return j5 == j6;
    }

    public static final float g(long j5) {
        return Math.min(Float.intBitsToFloat((int) ((j5 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j5 & 2147483647L)));
    }

    public static int h(long j5) {
        return Long.hashCode(j5);
    }

    public static final boolean i(long j5) {
        return (j5 == 9205357640488583168L) | (Float.intBitsToFloat((int) (j5 >> 32)) <= 0.0f) | (Float.intBitsToFloat((int) (j5 & 4294967295L)) <= 0.0f);
    }

    public static String j(long j5) {
        if (j5 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + c.a(Float.intBitsToFloat((int) (j5 >> 32)), 1) + ", " + c.a(Float.intBitsToFloat((int) (j5 & 4294967295L)), 1) + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f3840a, obj);
    }

    public int hashCode() {
        return h(this.f3840a);
    }

    public final /* synthetic */ long k() {
        return this.f3840a;
    }

    public String toString() {
        return j(this.f3840a);
    }

    public static long d(long j5) {
        return j5;
    }
}
