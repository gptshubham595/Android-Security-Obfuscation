package p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4037a = a.f4038a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f4038a = new a();

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: m, reason: collision with root package name */
        public static final b f4039m = new b("CounterClockwise", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final b f4040n = new b("Clockwise", 1);

        /* renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ b[] f4041o;

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ p3.a f4042p;

        static {
            b[] bVarArrA = a();
            f4041o = bVarArrA;
            f4042p = p3.b.a(bVarArrA);
        }

        private b(String str, int i5) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f4039m, f4040n};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f4041o.clone();
        }
    }

    static /* synthetic */ void f(m1 m1Var, o0.i iVar, b bVar, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i5 & 2) != 0) {
            bVar = b.f4039m;
        }
        m1Var.b(iVar, bVar);
    }

    static /* synthetic */ void g(m1 m1Var, o0.g gVar, b bVar, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i5 & 2) != 0) {
            bVar = b.f4039m;
        }
        m1Var.a(gVar, bVar);
    }

    void a(o0.g gVar, b bVar);

    void b(o0.i iVar, b bVar);

    boolean c();

    boolean d(m1 m1Var, m1 m1Var2, int i5);

    void e();

    o0.g getBounds();

    void h();

    boolean isEmpty();
}
