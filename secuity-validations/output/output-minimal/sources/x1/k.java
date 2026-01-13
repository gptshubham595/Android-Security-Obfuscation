package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6062b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f6063c = h(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f6064d = h(2);

    /* renamed from: e, reason: collision with root package name */
    private static final int f6065e = h(3);

    /* renamed from: f, reason: collision with root package name */
    private static final int f6066f = h(4);

    /* renamed from: g, reason: collision with root package name */
    private static final int f6067g = h(5);

    /* renamed from: h, reason: collision with root package name */
    private static final int f6068h = h(Integer.MIN_VALUE);

    /* renamed from: a, reason: collision with root package name */
    private final int f6069a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return k.f6065e;
        }

        public final int b() {
            return k.f6066f;
        }

        public final int c() {
            return k.f6067g;
        }

        public final int d() {
            return k.f6063c;
        }

        public final int e() {
            return k.f6064d;
        }

        public final int f() {
            return k.f6068h;
        }

        private a() {
        }
    }

    private /* synthetic */ k(int i5) {
        this.f6069a = i5;
    }

    public static final /* synthetic */ k g(int i5) {
        return new k(i5);
    }

    public static boolean i(int i5, Object obj) {
        return (obj instanceof k) && i5 == ((k) obj).m();
    }

    public static final boolean j(int i5, int i6) {
        return i5 == i6;
    }

    public static int k(int i5) {
        return Integer.hashCode(i5);
    }

    public static String l(int i5) {
        return j(i5, f6063c) ? "Ltr" : j(i5, f6064d) ? "Rtl" : j(i5, f6065e) ? "Content" : j(i5, f6066f) ? "ContentOrLtr" : j(i5, f6067g) ? "ContentOrRtl" : j(i5, f6068h) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return i(this.f6069a, obj);
    }

    public int hashCode() {
        return k(this.f6069a);
    }

    public final /* synthetic */ int m() {
        return this.f6069a;
    }

    public String toString() {
        return l(this.f6069a);
    }

    public static int h(int i5) {
        return i5;
    }
}
