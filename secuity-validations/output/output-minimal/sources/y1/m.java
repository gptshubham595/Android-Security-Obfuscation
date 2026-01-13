package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6131b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f6132c = d(0);

    /* renamed from: d, reason: collision with root package name */
    private static final long f6133d = d(9223372034707292159L);

    /* renamed from: a, reason: collision with root package name */
    private final long f6134a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return m.f6133d;
        }

        public final long b() {
            return m.f6132c;
        }

        private a() {
        }
    }

    private /* synthetic */ m(long j5) {
        this.f6134a = j5;
    }

    public static final /* synthetic */ m c(long j5) {
        return new m(j5);
    }

    public static boolean e(long j5, Object obj) {
        return (obj instanceof m) && j5 == ((m) obj).m();
    }

    public static final boolean f(long j5, long j6) {
        return j5 == j6;
    }

    public static final int g(long j5) {
        return (int) (j5 >> 32);
    }

    public static final int h(long j5) {
        return (int) (j5 & 4294967295L);
    }

    public static int i(long j5) {
        return Long.hashCode(j5);
    }

    public static final long j(long j5, long j6) {
        return d(((((int) (j5 >> 32)) - ((int) (j6 >> 32))) << 32) | ((((int) (j5 & 4294967295L)) - ((int) (j6 & 4294967295L))) & 4294967295L));
    }

    public static final long k(long j5, long j6) {
        return d(((((int) (j5 >> 32)) + ((int) (j6 >> 32))) << 32) | ((((int) (j5 & 4294967295L)) + ((int) (j6 & 4294967295L))) & 4294967295L));
    }

    public static String l(long j5) {
        return '(' + g(j5) + ", " + h(j5) + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f6134a, obj);
    }

    public int hashCode() {
        return i(this.f6134a);
    }

    public final /* synthetic */ long m() {
        return this.f6134a;
    }

    public String toString() {
        return l(this.f6134a);
    }

    public static long d(long j5) {
        return j5;
    }
}
