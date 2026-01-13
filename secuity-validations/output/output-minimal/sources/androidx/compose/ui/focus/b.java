package androidx.compose.ui.focus;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f174b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f175c = j(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f176d = j(2);

    /* renamed from: e, reason: collision with root package name */
    private static final int f177e = j(3);

    /* renamed from: f, reason: collision with root package name */
    private static final int f178f = j(4);

    /* renamed from: g, reason: collision with root package name */
    private static final int f179g = j(5);

    /* renamed from: h, reason: collision with root package name */
    private static final int f180h = j(6);

    /* renamed from: i, reason: collision with root package name */
    private static final int f181i = j(7);

    /* renamed from: j, reason: collision with root package name */
    private static final int f182j = j(8);

    /* renamed from: a, reason: collision with root package name */
    private final int f183a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return b.f180h;
        }

        public final int b() {
            return b.f181i;
        }

        public final int c() {
            return b.f182j;
        }

        public final int d() {
            return b.f177e;
        }

        public final int e() {
            return b.f175c;
        }

        public final int f() {
            return b.f176d;
        }

        public final int g() {
            return b.f178f;
        }

        public final int h() {
            return b.f179g;
        }

        private a() {
        }
    }

    private /* synthetic */ b(int i5) {
        this.f183a = i5;
    }

    public static final /* synthetic */ b i(int i5) {
        return new b(i5);
    }

    public static boolean k(int i5, Object obj) {
        return (obj instanceof b) && i5 == ((b) obj).o();
    }

    public static final boolean l(int i5, int i6) {
        return i5 == i6;
    }

    public static int m(int i5) {
        return Integer.hashCode(i5);
    }

    public static String n(int i5) {
        return l(i5, f175c) ? "Next" : l(i5, f176d) ? "Previous" : l(i5, f177e) ? "Left" : l(i5, f178f) ? "Right" : l(i5, f179g) ? "Up" : l(i5, f180h) ? "Down" : l(i5, f181i) ? "Enter" : l(i5, f182j) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return k(this.f183a, obj);
    }

    public int hashCode() {
        return m(this.f183a);
    }

    public final /* synthetic */ int o() {
        return this.f183a;
    }

    public String toString() {
        return n(this.f183a);
    }

    public static int j(int i5) {
        return i5;
    }
}
