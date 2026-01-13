package q1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final a f4304b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f4305c = d(0);

    /* renamed from: d, reason: collision with root package name */
    private static final int f4306d = d(1);

    /* renamed from: a, reason: collision with root package name */
    private final int f4307a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return p.f4306d;
        }

        public final int b() {
            return p.f4305c;
        }

        private a() {
        }
    }

    private /* synthetic */ p(int i5) {
        this.f4307a = i5;
    }

    public static final /* synthetic */ p c(int i5) {
        return new p(i5);
    }

    public static boolean e(int i5, Object obj) {
        return (obj instanceof p) && i5 == ((p) obj).i();
    }

    public static final boolean f(int i5, int i6) {
        return i5 == i6;
    }

    public static int g(int i5) {
        return Integer.hashCode(i5);
    }

    public static String h(int i5) {
        return f(i5, f4305c) ? "Normal" : f(i5, f4306d) ? "Italic" : "Invalid";
    }

    public boolean equals(Object obj) {
        return e(this.f4307a, obj);
    }

    public int hashCode() {
        return g(this.f4307a);
    }

    public final /* synthetic */ int i() {
        return this.f4307a;
    }

    public String toString() {
        return h(this.f4307a);
    }

    public static int d(int i5) {
        return i5;
    }
}
