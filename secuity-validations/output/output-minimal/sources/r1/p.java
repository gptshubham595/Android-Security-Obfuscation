package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final a f4450b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f4451c = j(-1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f4452d = j(1);

    /* renamed from: e, reason: collision with root package name */
    private static final int f4453e = j(0);

    /* renamed from: f, reason: collision with root package name */
    private static final int f4454f = j(2);

    /* renamed from: g, reason: collision with root package name */
    private static final int f4455g = j(3);

    /* renamed from: h, reason: collision with root package name */
    private static final int f4456h = j(4);

    /* renamed from: i, reason: collision with root package name */
    private static final int f4457i = j(5);

    /* renamed from: j, reason: collision with root package name */
    private static final int f4458j = j(6);

    /* renamed from: k, reason: collision with root package name */
    private static final int f4459k = j(7);

    /* renamed from: a, reason: collision with root package name */
    private final int f4460a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return p.f4452d;
        }

        public final int b() {
            return p.f4459k;
        }

        public final int c() {
            return p.f4454f;
        }

        public final int d() {
            return p.f4458j;
        }

        public final int e() {
            return p.f4453e;
        }

        public final int f() {
            return p.f4457i;
        }

        public final int g() {
            return p.f4455g;
        }

        public final int h() {
            return p.f4456h;
        }

        private a() {
        }
    }

    private /* synthetic */ p(int i5) {
        this.f4460a = i5;
    }

    public static final /* synthetic */ p i(int i5) {
        return new p(i5);
    }

    public static boolean k(int i5, Object obj) {
        return (obj instanceof p) && i5 == ((p) obj).o();
    }

    public static final boolean l(int i5, int i6) {
        return i5 == i6;
    }

    public static int m(int i5) {
        return Integer.hashCode(i5);
    }

    public static String n(int i5) {
        return l(i5, f4451c) ? "Unspecified" : l(i5, f4453e) ? "None" : l(i5, f4452d) ? "Default" : l(i5, f4454f) ? "Go" : l(i5, f4455g) ? "Search" : l(i5, f4456h) ? "Send" : l(i5, f4457i) ? "Previous" : l(i5, f4458j) ? "Next" : l(i5, f4459k) ? "Done" : "Invalid";
    }

    public boolean equals(Object obj) {
        return k(this.f4460a, obj);
    }

    public int hashCode() {
        return m(this.f4460a);
    }

    public final /* synthetic */ int o() {
        return this.f4460a;
    }

    public String toString() {
        return n(this.f4460a);
    }

    private static int j(int i5) {
        return i5;
    }
}
