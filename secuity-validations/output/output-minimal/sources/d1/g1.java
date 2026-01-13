package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g1 implements l1 {

    /* renamed from: n, reason: collision with root package name */
    public static final b f1684n = new b(null);

    /* renamed from: o, reason: collision with root package name */
    public static final int f1685o = 8;

    /* renamed from: p, reason: collision with root package name */
    private static final u3.l f1686p = a.f1688n;

    /* renamed from: m, reason: collision with root package name */
    private final e1 f1687m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f1688n = new a();

        a() {
            super(1);
        }

        public final void c(g1 g1Var) {
            if (g1Var.T()) {
                g1Var.b().h0();
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((g1) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        public final u3.l a() {
            return g1.f1686p;
        }

        private b() {
        }
    }

    public g1(e1 e1Var) {
        this.f1687m = e1Var;
    }

    @Override // d1.l1
    public boolean T() {
        return this.f1687m.X().c1();
    }

    public final e1 b() {
        return this.f1687m;
    }
}
