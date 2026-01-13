package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m2 {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3672b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f3673c = n2.a(0);

    /* renamed from: a, reason: collision with root package name */
    private final long f3674a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return m2.f3673c;
        }

        private a() {
        }
    }

    private /* synthetic */ m2(long j5) {
        this.f3674a = j5;
    }

    public static final /* synthetic */ m2 b(long j5) {
        return new m2(j5);
    }

    public static boolean d(long j5, Object obj) {
        return (obj instanceof m2) && j5 == ((m2) obj).n();
    }

    public static final boolean e(long j5, long j6) {
        return j5 == j6;
    }

    public static final boolean f(long j5) {
        return k(j5) == g(j5);
    }

    public static final int g(long j5) {
        return (int) (j5 & 4294967295L);
    }

    public static final int h(long j5) {
        return i(j5) - j(j5);
    }

    public static final int i(long j5) {
        return Math.max(k(j5), g(j5));
    }

    public static final int j(long j5) {
        return Math.min(k(j5), g(j5));
    }

    public static final int k(long j5) {
        return (int) (j5 >> 32);
    }

    public static int l(long j5) {
        return Long.hashCode(j5);
    }

    public static String m(long j5) {
        return "TextRange(" + k(j5) + ", " + g(j5) + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f3674a, obj);
    }

    public int hashCode() {
        return l(this.f3674a);
    }

    public final /* synthetic */ long n() {
        return this.f3674a;
    }

    public String toString() {
        return m(this.f3674a);
    }

    public static long c(long j5) {
        return j5;
    }
}
