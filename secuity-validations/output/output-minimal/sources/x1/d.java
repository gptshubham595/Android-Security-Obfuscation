package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final a f5997b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f5998c = e(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f5999d = e(2);

    /* renamed from: e, reason: collision with root package name */
    private static final int f6000e = e(Integer.MIN_VALUE);

    /* renamed from: a, reason: collision with root package name */
    private final int f6001a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return d.f5999d;
        }

        public final int b() {
            return d.f5998c;
        }

        public final int c() {
            return d.f6000e;
        }

        private a() {
        }
    }

    private /* synthetic */ d(int i5) {
        this.f6001a = i5;
    }

    public static final /* synthetic */ d d(int i5) {
        return new d(i5);
    }

    public static boolean f(int i5, Object obj) {
        return (obj instanceof d) && i5 == ((d) obj).j();
    }

    public static final boolean g(int i5, int i6) {
        return i5 == i6;
    }

    public static int h(int i5) {
        return Integer.hashCode(i5);
    }

    public static String i(int i5) {
        return g(i5, f5998c) ? "Hyphens.None" : g(i5, f5999d) ? "Hyphens.Auto" : g(i5, f6000e) ? "Hyphens.Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return f(this.f6001a, obj);
    }

    public int hashCode() {
        return h(this.f6001a);
    }

    public final /* synthetic */ int j() {
        return this.f6001a;
    }

    public String toString() {
        return i(this.f6001a);
    }

    private static int e(int i5) {
        return i5;
    }
}
