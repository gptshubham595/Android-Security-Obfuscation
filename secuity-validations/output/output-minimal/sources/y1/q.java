package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6141b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f6142c = c(0);

    /* renamed from: a, reason: collision with root package name */
    private final long f6143a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return q.f6142c;
        }

        private a() {
        }
    }

    private /* synthetic */ q(long j5) {
        this.f6143a = j5;
    }

    public static final /* synthetic */ q b(long j5) {
        return new q(j5);
    }

    public static boolean d(long j5, Object obj) {
        return (obj instanceof q) && j5 == ((q) obj).j();
    }

    public static final boolean e(long j5, long j6) {
        return j5 == j6;
    }

    public static final int f(long j5) {
        return (int) (j5 & 4294967295L);
    }

    public static final int g(long j5) {
        return (int) (j5 >> 32);
    }

    public static int h(long j5) {
        return Long.hashCode(j5);
    }

    public static String i(long j5) {
        return ((int) (j5 >> 32)) + " x " + ((int) (j5 & 4294967295L));
    }

    public boolean equals(Object obj) {
        return d(this.f6143a, obj);
    }

    public int hashCode() {
        return h(this.f6143a);
    }

    public final /* synthetic */ long j() {
        return this.f6143a;
    }

    public String toString() {
        return i(this.f6143a);
    }

    public static long c(long j5) {
        return j5;
    }
}
