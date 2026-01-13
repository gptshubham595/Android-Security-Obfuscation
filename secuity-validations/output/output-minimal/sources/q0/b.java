package q0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4155a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final long f4156b;

    /* renamed from: c, reason: collision with root package name */
    private static final long f4157c;

    /* renamed from: d, reason: collision with root package name */
    private static final long f4158d;

    /* renamed from: e, reason: collision with root package name */
    private static final long f4159e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return b.f4158d;
        }

        public final long b() {
            return b.f4156b;
        }

        public final long c() {
            return b.f4157c;
        }

        private a() {
        }
    }

    static {
        long j5 = 3;
        long j6 = j5 << 32;
        f4156b = d((0 & 4294967295L) | j6);
        f4157c = d((1 & 4294967295L) | j6);
        f4158d = d(j6 | (2 & 4294967295L));
        f4159e = d((j5 & 4294967295L) | (4 << 32));
    }

    public static final boolean e(long j5, long j6) {
        return j5 == j6;
    }

    public static final int f(long j5) {
        return (int) (j5 >> 32);
    }

    public static int g(long j5) {
        return Long.hashCode(j5);
    }

    public static String h(long j5) {
        return e(j5, f4156b) ? "Rgb" : e(j5, f4157c) ? "Xyz" : e(j5, f4158d) ? "Lab" : e(j5, f4159e) ? "Cmyk" : "Unknown";
    }

    public static long d(long j5) {
        return j5;
    }
}
