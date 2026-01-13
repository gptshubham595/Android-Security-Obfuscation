package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final m f1741a;

    /* renamed from: b, reason: collision with root package name */
    private final m f1742b;

    /* renamed from: c, reason: collision with root package name */
    private final m f1743c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1744a;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.f1853m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.f1854n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.f1855o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y.f1856p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1744a = iArr;
        }
    }

    public o(boolean z4) {
        this.f1741a = new m(z4);
        this.f1742b = new m(z4);
        this.f1743c = new m(z4);
    }

    public final void d(g0 g0Var, y yVar) {
        int i5 = a.f1744a[yVar.ordinal()];
        if (i5 == 1) {
            this.f1741a.a(g0Var);
            this.f1743c.a(g0Var);
            return;
        }
        if (i5 == 2) {
            this.f1742b.a(g0Var);
            this.f1743c.a(g0Var);
            return;
        }
        if (i5 == 3) {
            if (g0Var.i0() != null) {
                this.f1743c.a(g0Var);
                return;
            } else {
                this.f1741a.a(g0Var);
                return;
            }
        }
        if (i5 != 4) {
            throw new i3.l();
        }
        if (g0Var.i0() != null) {
            this.f1743c.a(g0Var);
        } else {
            this.f1742b.a(g0Var);
        }
    }

    public final boolean e(g0 g0Var) {
        return this.f1741a.b(g0Var) || this.f1742b.b(g0Var) || this.f1743c.b(g0Var);
    }

    public final boolean f(g0 g0Var, boolean z4) {
        boolean z5 = g0Var.i0() == null;
        boolean z6 = this.f1741a.b(g0Var) || this.f1742b.b(g0Var);
        return z4 ? !z5 && z6 : (z5 && z6) || this.f1743c.b(g0Var);
    }

    public final boolean g() {
        return (this.f1743c.c() || this.f1741a.c()) ? false : true;
    }

    public final boolean h() {
        return this.f1741a.c() && this.f1743c.c() && this.f1742b.c();
    }

    public final boolean i() {
        return !h();
    }

    public final boolean j(g0 g0Var) {
        return this.f1743c.e(g0Var) || this.f1741a.e(g0Var) || this.f1742b.e(g0Var);
    }
}
