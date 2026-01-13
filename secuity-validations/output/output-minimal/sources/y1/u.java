package y1;

import y1.w;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6149b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final w[] f6150c;

    /* renamed from: d, reason: collision with root package name */
    private static final long f6151d;

    /* renamed from: a, reason: collision with root package name */
    private final long f6152a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return u.f6151d;
        }

        private a() {
        }
    }

    static {
        w.a aVar = w.f6153b;
        f6150c = new w[]{w.d(aVar.c()), w.d(aVar.b()), w.d(aVar.a())};
        f6151d = v.f(0L, Float.NaN);
    }

    private /* synthetic */ u(long j5) {
        this.f6152a = j5;
    }

    public static final /* synthetic */ u b(long j5) {
        return new u(j5);
    }

    public static boolean d(long j5, Object obj) {
        return (obj instanceof u) && j5 == ((u) obj).k();
    }

    public static final boolean e(long j5, long j6) {
        return j5 == j6;
    }

    public static final long f(long j5) {
        return j5 & 1095216660480L;
    }

    public static final long g(long j5) {
        return f6150c[(int) (f(j5) >>> 32)].j();
    }

    public static final float h(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static int i(long j5) {
        return Long.hashCode(j5);
    }

    public static String j(long j5) {
        long jG = g(j5);
        w.a aVar = w.f6153b;
        if (w.g(jG, aVar.c())) {
            return "Unspecified";
        }
        if (w.g(jG, aVar.b())) {
            return h(j5) + ".sp";
        }
        if (!w.g(jG, aVar.a())) {
            return "Invalid";
        }
        return h(j5) + ".em";
    }

    public boolean equals(Object obj) {
        return d(this.f6152a, obj);
    }

    public int hashCode() {
        return i(this.f6152a);
    }

    public final /* synthetic */ long k() {
        return this.f6152a;
    }

    public String toString() {
        return j(this.f6152a);
    }

    public static long c(long j5) {
        return j5;
    }
}
