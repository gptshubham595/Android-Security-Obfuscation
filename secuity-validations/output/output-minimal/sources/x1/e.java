package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6002b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f6003c;

    /* renamed from: d, reason: collision with root package name */
    private static final int f6004d;

    /* renamed from: e, reason: collision with root package name */
    private static final int f6005e;

    /* renamed from: f, reason: collision with root package name */
    private static final int f6006f;

    /* renamed from: a, reason: collision with root package name */
    private final int f6007a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return e.f6003c;
        }

        public final int b() {
            return e.f6006f;
        }

        private a() {
        }
    }

    static {
        b.a aVar = b.f6008a;
        int iC = aVar.c();
        c.a aVar2 = c.f6013a;
        int iC2 = aVar2.c();
        d.a aVar3 = d.f6019a;
        f6003c = d(f.e(iC, iC2, aVar3.a()));
        f6004d = d(f.e(aVar.a(), aVar2.b(), aVar3.b()));
        f6005e = d(f.e(aVar.b(), aVar2.d(), aVar3.a()));
        f6006f = d(0);
    }

    private /* synthetic */ e(int i5) {
        this.f6007a = i5;
    }

    public static final /* synthetic */ e c(int i5) {
        return new e(i5);
    }

    public static boolean e(int i5, Object obj) {
        return (obj instanceof e) && i5 == ((e) obj).l();
    }

    public static final boolean f(int i5, int i6) {
        return i5 == i6;
    }

    public static final int g(int i5) {
        return b.d(f.f(i5));
    }

    public static final int h(int i5) {
        return c.e(f.g(i5));
    }

    public static final int i(int i5) {
        return d.c(f.h(i5));
    }

    public static int j(int i5) {
        return Integer.hashCode(i5);
    }

    public static String k(int i5) {
        return "LineBreak(strategy=" + ((Object) b.f(g(i5))) + ", strictness=" + ((Object) c.g(h(i5))) + ", wordBreak=" + ((Object) d.e(i(i5))) + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f6007a, obj);
    }

    public int hashCode() {
        return j(this.f6007a);
    }

    public final /* synthetic */ int l() {
        return this.f6007a;
    }

    public String toString() {
        return k(this.f6007a);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f6008a = new a(null);

        /* renamed from: b, reason: collision with root package name */
        private static final int f6009b = d(1);

        /* renamed from: c, reason: collision with root package name */
        private static final int f6010c = d(2);

        /* renamed from: d, reason: collision with root package name */
        private static final int f6011d = d(3);

        /* renamed from: e, reason: collision with root package name */
        private static final int f6012e = d(0);

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public /* synthetic */ a(v3.h hVar) {
                this();
            }

            public final int a() {
                return b.f6011d;
            }

            public final int b() {
                return b.f6010c;
            }

            public final int c() {
                return b.f6009b;
            }

            private a() {
            }
        }

        public static final boolean e(int i5, int i6) {
            return i5 == i6;
        }

        public static String f(int i5) {
            return e(i5, f6009b) ? "Strategy.Simple" : e(i5, f6010c) ? "Strategy.HighQuality" : e(i5, f6011d) ? "Strategy.Balanced" : e(i5, f6012e) ? "Strategy.Unspecified" : "Invalid";
        }

        public static int d(int i5) {
            return i5;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final a f6013a = new a(null);

        /* renamed from: b, reason: collision with root package name */
        private static final int f6014b = e(1);

        /* renamed from: c, reason: collision with root package name */
        private static final int f6015c = e(2);

        /* renamed from: d, reason: collision with root package name */
        private static final int f6016d = e(3);

        /* renamed from: e, reason: collision with root package name */
        private static final int f6017e = e(4);

        /* renamed from: f, reason: collision with root package name */
        private static final int f6018f = e(0);

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public /* synthetic */ a(v3.h hVar) {
                this();
            }

            public final int a() {
                return c.f6014b;
            }

            public final int b() {
                return c.f6015c;
            }

            public final int c() {
                return c.f6016d;
            }

            public final int d() {
                return c.f6017e;
            }

            private a() {
            }
        }

        public static final boolean f(int i5, int i6) {
            return i5 == i6;
        }

        public static String g(int i5) {
            return f(i5, f6014b) ? "Strictness.None" : f(i5, f6015c) ? "Strictness.Loose" : f(i5, f6016d) ? "Strictness.Normal" : f(i5, f6017e) ? "Strictness.Strict" : f(i5, f6018f) ? "Strictness.Unspecified" : "Invalid";
        }

        public static int e(int i5) {
            return i5;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final a f6019a = new a(null);

        /* renamed from: b, reason: collision with root package name */
        private static final int f6020b = c(1);

        /* renamed from: c, reason: collision with root package name */
        private static final int f6021c = c(2);

        /* renamed from: d, reason: collision with root package name */
        private static final int f6022d = c(0);

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public /* synthetic */ a(v3.h hVar) {
                this();
            }

            public final int a() {
                return d.f6020b;
            }

            public final int b() {
                return d.f6021c;
            }

            private a() {
            }
        }

        public static final boolean d(int i5, int i6) {
            return i5 == i6;
        }

        public static String e(int i5) {
            return d(i5, f6020b) ? "WordBreak.None" : d(i5, f6021c) ? "WordBreak.Phrase" : d(i5, f6022d) ? "WordBreak.Unspecified" : "Invalid";
        }

        public static int c(int i5) {
            return i5;
        }
    }

    public static int d(int i5) {
        return i5;
    }
}
