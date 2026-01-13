package q1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final a f4308b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f4309c = c(0);

    /* renamed from: d, reason: collision with root package name */
    private static final int f4310d = c(1);

    /* renamed from: e, reason: collision with root package name */
    private static final int f4311e = c(2);

    /* renamed from: f, reason: collision with root package name */
    private static final int f4312f = c(65535);

    /* renamed from: a, reason: collision with root package name */
    private final int f4313a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return q.f4312f;
        }

        private a() {
        }
    }

    private /* synthetic */ q(int i5) {
        this.f4313a = i5;
    }

    public static final /* synthetic */ q b(int i5) {
        return new q(i5);
    }

    public static boolean d(int i5, Object obj) {
        return (obj instanceof q) && i5 == ((q) obj).h();
    }

    public static final boolean e(int i5, int i6) {
        return i5 == i6;
    }

    public static int f(int i5) {
        return Integer.hashCode(i5);
    }

    public static String g(int i5) {
        return e(i5, f4309c) ? "None" : e(i5, f4310d) ? "Weight" : e(i5, f4311e) ? "Style" : e(i5, f4312f) ? "All" : "Invalid";
    }

    public boolean equals(Object obj) {
        return d(this.f4313a, obj);
    }

    public final /* synthetic */ int h() {
        return this.f4313a;
    }

    public int hashCode() {
        return f(this.f4313a);
    }

    public String toString() {
        return g(this.f4313a);
    }

    public static int c(int i5) {
        return i5;
    }
}
