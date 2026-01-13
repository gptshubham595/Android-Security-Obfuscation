package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: c, reason: collision with root package name */
    public static final a f6083c;

    /* renamed from: d, reason: collision with root package name */
    private static final r f6084d;

    /* renamed from: e, reason: collision with root package name */
    private static final r f6085e;

    /* renamed from: a, reason: collision with root package name */
    private final int f6086a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f6087b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final r a() {
            return r.f6084d;
        }

        private a() {
        }
    }

    static {
        v3.h hVar = null;
        f6083c = new a(hVar);
        b.a aVar = b.f6088b;
        f6084d = new r(aVar.a(), false, hVar);
        f6085e = new r(aVar.b(), true, hVar);
    }

    public /* synthetic */ r(int i5, boolean z4, v3.h hVar) {
        this(i5, z4);
    }

    public final int b() {
        return this.f6086a;
    }

    public final boolean c() {
        return this.f6087b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return b.g(this.f6086a, rVar.f6086a) && this.f6087b == rVar.f6087b;
    }

    public int hashCode() {
        return (b.h(this.f6086a) * 31) + Boolean.hashCode(this.f6087b);
    }

    public String toString() {
        return v3.n.a(this, f6084d) ? "TextMotion.Static" : v3.n.a(this, f6085e) ? "TextMotion.Animated" : "Invalid";
    }

    private r(int i5, boolean z4) {
        this.f6086a = i5;
        this.f6087b = z4;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: b, reason: collision with root package name */
        public static final a f6088b = new a(null);

        /* renamed from: c, reason: collision with root package name */
        private static final int f6089c = e(1);

        /* renamed from: d, reason: collision with root package name */
        private static final int f6090d = e(2);

        /* renamed from: e, reason: collision with root package name */
        private static final int f6091e = e(3);

        /* renamed from: a, reason: collision with root package name */
        private final int f6092a;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public /* synthetic */ a(v3.h hVar) {
                this();
            }

            public final int a() {
                return b.f6090d;
            }

            public final int b() {
                return b.f6089c;
            }

            public final int c() {
                return b.f6091e;
            }

            private a() {
            }
        }

        private /* synthetic */ b(int i5) {
            this.f6092a = i5;
        }

        public static final /* synthetic */ b d(int i5) {
            return new b(i5);
        }

        public static boolean f(int i5, Object obj) {
            return (obj instanceof b) && i5 == ((b) obj).j();
        }

        public static final boolean g(int i5, int i6) {
            return i5 == i6;
        }

        public static int h(int i5) {
            return Integer.hashCode(i5);
        }

        public static String i(int i5) {
            return g(i5, f6089c) ? "Linearity.Linear" : g(i5, f6090d) ? "Linearity.FontHinting" : g(i5, f6091e) ? "Linearity.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return f(this.f6092a, obj);
        }

        public int hashCode() {
            return h(this.f6092a);
        }

        public final /* synthetic */ int j() {
            return this.f6092a;
        }

        public String toString() {
            return i(this.f6092a);
        }

        private static int e(int i5) {
            return i5;
        }
    }
}
