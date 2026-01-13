package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i3 implements d {

    /* renamed from: d, reason: collision with root package name */
    public static final a f5327d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f5328e = 8;

    /* renamed from: a, reason: collision with root package name */
    private final i.c0 f5329a = new i.c0(0, 1, null);

    /* renamed from: b, reason: collision with root package name */
    private final i.j0 f5330b = new i.j0(0, 1, null);

    /* renamed from: c, reason: collision with root package name */
    private Object f5331c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public i3(Object obj) {
        this.f5331c = obj;
    }

    @Override // v.d
    public Object a() {
        return this.f5331c;
    }

    @Override // v.d
    public void b(int i5, int i6) {
        this.f5329a.f(2);
        this.f5329a.f(i5);
        this.f5329a.f(i6);
    }

    @Override // v.d
    public void c(int i5, Object obj) {
        this.f5329a.f(5);
        this.f5329a.f(i5);
        this.f5330b.k(obj);
    }

    @Override // v.d
    public void clear() {
        this.f5329a.f(4);
    }

    @Override // v.d
    public void d(Object obj) {
        this.f5329a.f(1);
        this.f5330b.k(obj);
    }

    @Override // v.d
    public void e() {
        this.f5329a.f(8);
    }

    @Override // v.d
    public void g(int i5, Object obj) {
        this.f5329a.f(6);
        this.f5329a.f(i5);
        this.f5330b.k(obj);
    }

    @Override // v.d
    public void i(u3.p pVar, Object obj) {
        this.f5329a.f(7);
        this.f5330b.k(pVar);
        this.f5330b.k(obj);
    }

    @Override // v.d
    public void j(int i5, int i6, int i7) {
        this.f5329a.f(3);
        this.f5329a.f(i5);
        this.f5329a.f(i6);
        this.f5329a.f(i7);
    }

    @Override // v.d
    public void k() {
        this.f5329a.f(0);
    }

    public final void l(d dVar, d0.n nVar) {
        Exception exc;
        int i5;
        i.c0 c0Var = this.f5329a;
        int i6 = c0Var.f2579b;
        i.j0 j0Var = this.f5330b;
        i.j0 j0Var2 = new i.j0(0, 1, null);
        dVar.f();
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i7 + 1;
            try {
                try {
                    switch (c0Var.b(i7)) {
                        case 0:
                            dVar.k();
                            i7 = i9;
                        case 1:
                            int i10 = i8 + 1;
                            dVar.d(j0Var.c(i8));
                            i8 = i10;
                            i7 = i9;
                        case 2:
                            int i11 = i7 + 2;
                            i7 += 3;
                            dVar.b(c0Var.b(i9), c0Var.b(i11));
                        case 3:
                            int i12 = i7 + 2;
                            try {
                                int i13 = i7 + 3;
                                try {
                                    i7 += 4;
                                    dVar.j(c0Var.b(i9), c0Var.b(i12), c0Var.b(i13));
                                } catch (Exception e5) {
                                    exc = e5;
                                    i7 = i13;
                                    throw new i(j0Var, j0Var2, c0Var, i7, exc);
                                }
                            } catch (Exception e6) {
                                exc = e6;
                                i7 = i12;
                            }
                        case 4:
                            dVar.clear();
                            i7 = i9;
                        case 5:
                            i7 += 2;
                            i5 = i8 + 1;
                            dVar.c(c0Var.b(i9), j0Var.c(i8));
                            i8 = i5;
                        case 6:
                            i7 += 2;
                            try {
                                i5 = i8 + 1;
                                dVar.g(c0Var.b(i9), j0Var.c(i8));
                                i8 = i5;
                            } catch (Exception e7) {
                                exc = e7;
                                throw new i(j0Var, j0Var2, c0Var, i7, exc);
                            }
                        case 7:
                            int i14 = i8 + 1;
                            Object objC = j0Var.c(i8);
                            v3.n.c(objC, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            i8 += 2;
                            dVar.i((u3.p) v3.d0.c(objC, 2), j0Var.c(i14));
                            i7 = i9;
                        case 8:
                            Object objA = dVar.a();
                            if (objA instanceof h) {
                                nVar.k((h) objA);
                            }
                            j0Var2.k(objA);
                            dVar.e();
                            i7 = i9;
                        default:
                            i7 = i9;
                    }
                } catch (Exception e8) {
                    exc = e8;
                    i7 = i9;
                }
            } catch (Throwable th) {
                dVar.h();
                throw th;
            }
        }
        if (!(i8 == j0Var.d())) {
            v.t("Applier operation size mismatch");
        }
        j0Var.n();
        c0Var.h();
        dVar.h();
    }
}
