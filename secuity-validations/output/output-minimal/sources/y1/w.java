package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6153b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f6154c = e(0);

    /* renamed from: d, reason: collision with root package name */
    private static final long f6155d = e(4294967296L);

    /* renamed from: e, reason: collision with root package name */
    private static final long f6156e = e(8589934592L);

    /* renamed from: a, reason: collision with root package name */
    private final long f6157a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return w.f6156e;
        }

        public final long b() {
            return w.f6155d;
        }

        public final long c() {
            return w.f6154c;
        }

        private a() {
        }
    }

    private /* synthetic */ w(long j5) {
        this.f6157a = j5;
    }

    public static final /* synthetic */ w d(long j5) {
        return new w(j5);
    }

    public static boolean f(long j5, Object obj) {
        return (obj instanceof w) && j5 == ((w) obj).j();
    }

    public static final boolean g(long j5, long j6) {
        return j5 == j6;
    }

    public static int h(long j5) {
        return Long.hashCode(j5);
    }

    public static String i(long j5) {
        return g(j5, f6154c) ? "Unspecified" : g(j5, f6155d) ? "Sp" : g(j5, f6156e) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        return f(this.f6157a, obj);
    }

    public int hashCode() {
        return h(this.f6157a);
    }

    public final /* synthetic */ long j() {
        return this.f6157a;
    }

    public String toString() {
        return i(this.f6157a);
    }

    public static long e(long j5) {
        return j5;
    }
}
