package androidx.compose.ui.platform;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: f, reason: collision with root package name */
    private static d f586f;

    /* renamed from: c, reason: collision with root package name */
    private n1.k2 f589c;

    /* renamed from: d, reason: collision with root package name */
    public static final a f584d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f585e = 8;

    /* renamed from: g, reason: collision with root package name */
    private static final x1.h f587g = x1.h.f6045n;

    /* renamed from: h, reason: collision with root package name */
    private static final x1.h f588h = x1.h.f6044m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final d a() {
            if (d.f586f == null) {
                d.f586f = new d(null);
            }
            d dVar = d.f586f;
            v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
            return dVar;
        }

        private a() {
        }
    }

    public /* synthetic */ d(v3.h hVar) {
        this();
    }

    private final int i(int i5, x1.h hVar) {
        n1.k2 k2Var = this.f589c;
        n1.k2 k2Var2 = null;
        if (k2Var == null) {
            v3.n.o("layoutResult");
            k2Var = null;
        }
        int iT = k2Var.t(i5);
        n1.k2 k2Var3 = this.f589c;
        if (k2Var3 == null) {
            v3.n.o("layoutResult");
            k2Var3 = null;
        }
        if (hVar != k2Var3.w(iT)) {
            n1.k2 k2Var4 = this.f589c;
            if (k2Var4 == null) {
                v3.n.o("layoutResult");
            } else {
                k2Var2 = k2Var4;
            }
            return k2Var2.t(i5);
        }
        n1.k2 k2Var5 = this.f589c;
        if (k2Var5 == null) {
            v3.n.o("layoutResult");
            k2Var5 = null;
        }
        return n1.k2.o(k2Var5, i5, false, 2, null) - 1;
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i5) {
        int iP;
        if (d().length() <= 0 || i5 <= 0) {
            return null;
        }
        if (i5 > d().length()) {
            n1.k2 k2Var = this.f589c;
            if (k2Var == null) {
                v3.n.o("layoutResult");
                k2Var = null;
            }
            iP = k2Var.p(d().length());
        } else {
            n1.k2 k2Var2 = this.f589c;
            if (k2Var2 == null) {
                v3.n.o("layoutResult");
                k2Var2 = null;
            }
            int iP2 = k2Var2.p(i5);
            iP = i(iP2, f588h) + 1 == i5 ? iP2 : iP2 - 1;
        }
        if (iP < 0) {
            return null;
        }
        return c(i(iP, f587g), i(iP, f588h) + 1);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i5) {
        int iP;
        if (d().length() <= 0 || i5 >= d().length()) {
            return null;
        }
        if (i5 < 0) {
            n1.k2 k2Var = this.f589c;
            if (k2Var == null) {
                v3.n.o("layoutResult");
                k2Var = null;
            }
            iP = k2Var.p(0);
        } else {
            n1.k2 k2Var2 = this.f589c;
            if (k2Var2 == null) {
                v3.n.o("layoutResult");
                k2Var2 = null;
            }
            int iP2 = k2Var2.p(i5);
            iP = i(iP2, f587g) == i5 ? iP2 : iP2 + 1;
        }
        n1.k2 k2Var3 = this.f589c;
        if (k2Var3 == null) {
            v3.n.o("layoutResult");
            k2Var3 = null;
        }
        if (iP >= k2Var3.m()) {
            return null;
        }
        return c(i(iP, f587g), i(iP, f588h) + 1);
    }

    public final void j(String str, n1.k2 k2Var) {
        f(str);
        this.f589c = k2Var;
    }

    private d() {
    }
}
