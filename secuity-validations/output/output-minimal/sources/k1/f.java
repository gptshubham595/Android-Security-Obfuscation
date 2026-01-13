package k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3086b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f3087c = k(0);

    /* renamed from: d, reason: collision with root package name */
    private static final int f3088d = k(1);

    /* renamed from: e, reason: collision with root package name */
    private static final int f3089e = k(2);

    /* renamed from: f, reason: collision with root package name */
    private static final int f3090f = k(3);

    /* renamed from: g, reason: collision with root package name */
    private static final int f3091g = k(4);

    /* renamed from: h, reason: collision with root package name */
    private static final int f3092h = k(5);

    /* renamed from: i, reason: collision with root package name */
    private static final int f3093i = k(6);

    /* renamed from: j, reason: collision with root package name */
    private static final int f3094j = k(7);

    /* renamed from: k, reason: collision with root package name */
    private static final int f3095k = k(8);

    /* renamed from: a, reason: collision with root package name */
    private final int f3096a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return f.f3087c;
        }

        public final int b() {
            return f.f3095k;
        }

        public final int c() {
            return f.f3088d;
        }

        public final int d() {
            return f.f3093i;
        }

        public final int e() {
            return f.f3092h;
        }

        public final int f() {
            return f.f3090f;
        }

        public final int g() {
            return f.f3089e;
        }

        public final int h() {
            return f.f3091g;
        }

        public final int i() {
            return f.f3094j;
        }

        private a() {
        }
    }

    private /* synthetic */ f(int i5) {
        this.f3096a = i5;
    }

    public static final /* synthetic */ f j(int i5) {
        return new f(i5);
    }

    public static boolean l(int i5, Object obj) {
        return (obj instanceof f) && i5 == ((f) obj).p();
    }

    public static final boolean m(int i5, int i6) {
        return i5 == i6;
    }

    public static int n(int i5) {
        return Integer.hashCode(i5);
    }

    public static String o(int i5) {
        return m(i5, f3087c) ? "Button" : m(i5, f3088d) ? "Checkbox" : m(i5, f3089e) ? "Switch" : m(i5, f3090f) ? "RadioButton" : m(i5, f3091g) ? "Tab" : m(i5, f3092h) ? "Image" : m(i5, f3093i) ? "DropdownList" : m(i5, f3094j) ? "Picker" : m(i5, f3095k) ? "Carousel" : "Unknown";
    }

    public boolean equals(Object obj) {
        return l(this.f3096a, obj);
    }

    public int hashCode() {
        return n(this.f3096a);
    }

    public final /* synthetic */ int p() {
        return this.f3096a;
    }

    public String toString() {
        return o(this.f3096a);
    }

    private static int k(int i5) {
        return i5;
    }
}
