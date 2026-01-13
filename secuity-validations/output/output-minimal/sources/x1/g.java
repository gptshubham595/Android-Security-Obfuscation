package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final b f6023d;

    /* renamed from: e, reason: collision with root package name */
    private static final g f6024e;

    /* renamed from: a, reason: collision with root package name */
    private final float f6025a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6026b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6027c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0096a f6028b = new C0096a(null);

        /* renamed from: c, reason: collision with root package name */
        private static final float f6029c = d(0.0f);

        /* renamed from: d, reason: collision with root package name */
        private static final float f6030d = d(0.5f);

        /* renamed from: e, reason: collision with root package name */
        private static final float f6031e = d(-1.0f);

        /* renamed from: f, reason: collision with root package name */
        private static final float f6032f = d(1.0f);

        /* renamed from: a, reason: collision with root package name */
        private final float f6033a;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: x1.g$a$a, reason: collision with other inner class name */
        public static final class C0096a {
            public /* synthetic */ C0096a(v3.h hVar) {
                this();
            }

            public final float a() {
                return a.f6030d;
            }

            public final float b() {
                return a.f6031e;
            }

            private C0096a() {
            }
        }

        private /* synthetic */ a(float f5) {
            this.f6033a = f5;
        }

        public static final /* synthetic */ a c(float f5) {
            return new a(f5);
        }

        public static float d(float f5) {
            if (!((0.0f <= f5 && f5 <= 1.0f) || f5 == -1.0f)) {
                s1.a.c("topRatio should be in [0..1] range or -1");
            }
            return f5;
        }

        public static boolean e(float f5, Object obj) {
            return (obj instanceof a) && Float.compare(f5, ((a) obj).i()) == 0;
        }

        public static final boolean f(float f5, float f6) {
            return Float.compare(f5, f6) == 0;
        }

        public static int g(float f5) {
            return Float.hashCode(f5);
        }

        public static String h(float f5) {
            if (f5 == f6029c) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f5 == f6030d) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f5 == f6031e) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f5 == f6032f) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f5 + ')';
        }

        public boolean equals(Object obj) {
            return e(this.f6033a, obj);
        }

        public int hashCode() {
            return g(this.f6033a);
        }

        public final /* synthetic */ float i() {
            return this.f6033a;
        }

        public String toString() {
            return h(this.f6033a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        public final g a() {
            return g.f6024e;
        }

        private b() {
        }
    }

    static {
        v3.h hVar = null;
        f6023d = new b(hVar);
        f6024e = new g(a.f6028b.b(), d.f6038b.a(), c.f6034b.a(), hVar);
    }

    public /* synthetic */ g(float f5, int i5, int i6, v3.h hVar) {
        this(f5, i5, i6);
    }

    public final float b() {
        return this.f6025a;
    }

    public final int c() {
        return this.f6027c;
    }

    public final int d() {
        return this.f6026b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return a.f(this.f6025a, gVar.f6025a) && d.f(this.f6026b, gVar.f6026b) && c.f(this.f6027c, gVar.f6027c);
    }

    public int hashCode() {
        return (((a.g(this.f6025a) * 31) + d.g(this.f6026b)) * 31) + c.g(this.f6027c);
    }

    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) a.h(this.f6025a)) + ", trim=" + ((Object) d.j(this.f6026b)) + ",mode=" + ((Object) c.h(this.f6027c)) + ')';
    }

    public /* synthetic */ g(float f5, int i5, v3.h hVar) {
        this(f5, i5);
    }

    private g(float f5, int i5, int i6) {
        this.f6025a = f5;
        this.f6026b = i5;
        this.f6027c = i6;
    }

    private g(float f5, int i5) {
        this(f5, i5, c.f6034b.a(), null);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public static final a f6034b = new a(null);

        /* renamed from: c, reason: collision with root package name */
        private static final int f6035c = d(0);

        /* renamed from: d, reason: collision with root package name */
        private static final int f6036d = d(1);

        /* renamed from: a, reason: collision with root package name */
        private final int f6037a;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public /* synthetic */ a(v3.h hVar) {
                this();
            }

            public final int a() {
                return c.f6035c;
            }

            public final int b() {
                return c.f6036d;
            }

            private a() {
            }
        }

        private /* synthetic */ c(int i5) {
            this.f6037a = i5;
        }

        public static final /* synthetic */ c c(int i5) {
            return new c(i5);
        }

        public static boolean e(int i5, Object obj) {
            return (obj instanceof c) && i5 == ((c) obj).i();
        }

        public static final boolean f(int i5, int i6) {
            return i5 == i6;
        }

        public static int g(int i5) {
            return Integer.hashCode(i5);
        }

        public static String h(int i5) {
            return "Mode(value=" + i5 + ')';
        }

        public boolean equals(Object obj) {
            return e(this.f6037a, obj);
        }

        public int hashCode() {
            return g(this.f6037a);
        }

        public final /* synthetic */ int i() {
            return this.f6037a;
        }

        public String toString() {
            return h(this.f6037a);
        }

        private static int d(int i5) {
            return i5;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d {

        /* renamed from: b, reason: collision with root package name */
        public static final a f6038b = new a(null);

        /* renamed from: c, reason: collision with root package name */
        private static final int f6039c = d(1);

        /* renamed from: d, reason: collision with root package name */
        private static final int f6040d = d(16);

        /* renamed from: e, reason: collision with root package name */
        private static final int f6041e = d(17);

        /* renamed from: f, reason: collision with root package name */
        private static final int f6042f = d(0);

        /* renamed from: a, reason: collision with root package name */
        private final int f6043a;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public /* synthetic */ a(v3.h hVar) {
                this();
            }

            public final int a() {
                return d.f6041e;
            }

            public final int b() {
                return d.f6042f;
            }

            private a() {
            }
        }

        private /* synthetic */ d(int i5) {
            this.f6043a = i5;
        }

        public static final /* synthetic */ d c(int i5) {
            return new d(i5);
        }

        public static boolean e(int i5, Object obj) {
            return (obj instanceof d) && i5 == ((d) obj).k();
        }

        public static final boolean f(int i5, int i6) {
            return i5 == i6;
        }

        public static int g(int i5) {
            return Integer.hashCode(i5);
        }

        public static final boolean h(int i5) {
            return (i5 & 1) > 0;
        }

        public static final boolean i(int i5) {
            return (i5 & 16) > 0;
        }

        public static String j(int i5) {
            return i5 == f6039c ? "LineHeightStyle.Trim.FirstLineTop" : i5 == f6040d ? "LineHeightStyle.Trim.LastLineBottom" : i5 == f6041e ? "LineHeightStyle.Trim.Both" : i5 == f6042f ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return e(this.f6043a, obj);
        }

        public int hashCode() {
            return g(this.f6043a);
        }

        public final /* synthetic */ int k() {
            return this.f6043a;
        }

        public String toString() {
            return j(this.f6043a);
        }

        private static int d(int i5) {
            return i5;
        }
    }
}
