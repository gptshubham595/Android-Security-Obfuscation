package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6048b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f6049c = i(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f6050d = i(2);

    /* renamed from: e, reason: collision with root package name */
    private static final int f6051e = i(3);

    /* renamed from: f, reason: collision with root package name */
    private static final int f6052f = i(4);

    /* renamed from: g, reason: collision with root package name */
    private static final int f6053g = i(5);

    /* renamed from: h, reason: collision with root package name */
    private static final int f6054h = i(6);

    /* renamed from: i, reason: collision with root package name */
    private static final int f6055i = i(Integer.MIN_VALUE);

    /* renamed from: a, reason: collision with root package name */
    private final int f6056a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return i.f6051e;
        }

        public final int b() {
            return i.f6054h;
        }

        public final int c() {
            return i.f6052f;
        }

        public final int d() {
            return i.f6049c;
        }

        public final int e() {
            return i.f6050d;
        }

        public final int f() {
            return i.f6053g;
        }

        public final int g() {
            return i.f6055i;
        }

        private a() {
        }
    }

    private /* synthetic */ i(int i5) {
        this.f6056a = i5;
    }

    public static final /* synthetic */ i h(int i5) {
        return new i(i5);
    }

    public static boolean j(int i5, Object obj) {
        return (obj instanceof i) && i5 == ((i) obj).n();
    }

    public static final boolean k(int i5, int i6) {
        return i5 == i6;
    }

    public static int l(int i5) {
        return Integer.hashCode(i5);
    }

    public static String m(int i5) {
        return k(i5, f6049c) ? "Left" : k(i5, f6050d) ? "Right" : k(i5, f6051e) ? "Center" : k(i5, f6052f) ? "Justify" : k(i5, f6053g) ? "Start" : k(i5, f6054h) ? "End" : k(i5, f6055i) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return j(this.f6056a, obj);
    }

    public int hashCode() {
        return l(this.f6056a);
    }

    public final /* synthetic */ int n() {
        return this.f6056a;
    }

    public String toString() {
        return m(this.f6056a);
    }

    public static int i(int i5) {
        return i5;
    }
}
