package d1;

import d1.g0;
import d1.k1;
import d1.s1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    private final g0 f1797a;

    /* renamed from: b, reason: collision with root package name */
    private final o f1798b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1799c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1800d;

    /* renamed from: e, reason: collision with root package name */
    private final h1 f1801e;

    /* renamed from: f, reason: collision with root package name */
    private final x.c f1802f;

    /* renamed from: g, reason: collision with root package name */
    private long f1803g;

    /* renamed from: h, reason: collision with root package name */
    private final x.c f1804h;

    /* renamed from: i, reason: collision with root package name */
    private y1.b f1805i;

    /* renamed from: j, reason: collision with root package name */
    private final n0 f1806j;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final g0 f1807a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f1808b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f1809c;

        public a(g0 g0Var, boolean z4, boolean z5) {
            this.f1807a = g0Var;
            this.f1808b = z4;
            this.f1809c = z5;
        }

        public final g0 a() {
            return this.f1807a;
        }

        public final boolean b() {
            return this.f1809c;
        }

        public final boolean c() {
            return this.f1808b;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1810a;

        static {
            int[] iArr = new int[g0.e.values().length];
            try {
                iArr[g0.e.f1668n.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g0.e.f1667m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g0.e.f1670p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g0.e.f1669o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g0.e.f1671q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f1810a = iArr;
        }
    }

    public s0(g0 g0Var) {
        this.f1797a = g0Var;
        k1.a aVar = k1.f1697e;
        o oVar = new o(aVar.a());
        this.f1798b = oVar;
        this.f1801e = new h1();
        this.f1802f = new x.c(new k1.b[16], 0);
        this.f1803g = 1L;
        x.c cVar = new x.c(new a[16], 0);
        this.f1804h = cVar;
        this.f1806j = aVar.a() ? new n0(g0Var, oVar, cVar.g()) : null;
    }

    private final void A(g0 g0Var) {
        x.c cVarF0 = g0Var.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var2 = (g0) objArr[i5];
            if (t(g0Var2)) {
                if (m0.a(g0Var2)) {
                    B(g0Var2, true);
                } else {
                    A(g0Var2);
                }
            }
        }
    }

    private final void B(g0 g0Var, boolean z4) {
        y1.b bVar;
        if (g0Var.x()) {
            return;
        }
        if (g0Var == this.f1797a) {
            bVar = this.f1805i;
            v3.n.b(bVar);
        } else {
            bVar = null;
        }
        if (z4) {
            g(g0Var, bVar);
        } else {
            h(g0Var, bVar);
        }
    }

    public static /* synthetic */ boolean H(s0 s0Var, g0 g0Var, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        return s0Var.G(g0Var, z4);
    }

    private final void d() {
        x.c cVar = this.f1802f;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((k1.b) objArr[i5]).d();
        }
        this.f1802f.h();
    }

    public static /* synthetic */ void f(s0 s0Var, boolean z4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        s0Var.e(z4);
    }

    private final boolean g(g0 g0Var, y1.b bVar) {
        if (g0Var.i0() == null) {
            return false;
        }
        boolean zW0 = bVar != null ? g0Var.W0(bVar) : g0.X0(g0Var, null, 1, null);
        g0 g0VarX0 = g0Var.x0();
        if (zW0 && g0VarX0 != null) {
            if (g0VarX0.i0() == null) {
                g0.x1(g0VarX0, false, false, false, 3, null);
                return zW0;
            }
            if (g0Var.o0() == g0.g.f1675m) {
                g0.t1(g0VarX0, false, false, false, 3, null);
                return zW0;
            }
            if (g0Var.o0() == g0.g.f1676n) {
                g0.r1(g0VarX0, false, 1, null);
            }
        }
        return zW0;
    }

    private final boolean h(g0 g0Var, y1.b bVar) {
        boolean zL1 = bVar != null ? g0Var.l1(bVar) : g0.m1(g0Var, null, 1, null);
        g0 g0VarX0 = g0Var.x0();
        if (zL1 && g0VarX0 != null) {
            if (g0Var.n0() == g0.g.f1675m) {
                g0.x1(g0VarX0, false, false, false, 3, null);
                return zL1;
            }
            if (g0Var.n0() == g0.g.f1676n) {
                g0.v1(g0VarX0, false, 1, null);
            }
        }
        return zL1;
    }

    private final void i() {
        if (this.f1804h.k() != 0) {
            x.c cVar = this.f1804h;
            Object[] objArr = cVar.f5856m;
            int iK = cVar.k();
            for (int i5 = 0; i5 < iK; i5++) {
                a aVar = (a) objArr[i5];
                if (aVar.a().w()) {
                    if (aVar.c()) {
                        g0.t1(aVar.a(), aVar.b(), false, false, 2, null);
                    } else {
                        g0.x1(aVar.a(), aVar.b(), false, false, 2, null);
                    }
                }
            }
            this.f1804h.h();
        }
    }

    private final void k(g0 g0Var, boolean z4) {
        x.c cVarF0 = g0Var.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var2 = (g0) objArr[i5];
            if ((!z4 && t(g0Var2)) || (z4 && q(g0Var2))) {
                if (m0.a(g0Var2) && !z4) {
                    if (g0Var2.g0() && this.f1798b.f(g0Var2, true)) {
                        z(g0Var2, true, false);
                    } else {
                        j(g0Var2, true);
                    }
                }
                y(g0Var2, z4);
                if (!w(g0Var2, z4)) {
                    k(g0Var2, z4);
                }
            }
        }
        y(g0Var, z4);
    }

    private final boolean l(g0 g0Var) {
        d1.b bVarO;
        d1.a aVarZ;
        if (g0Var.g0()) {
            return (g0Var.o0() == g0.g.f1677o && ((bVarO = g0Var.c0().o()) == null || (aVarZ = bVarO.z()) == null || !aVarZ.k())) ? false : true;
        }
        return false;
    }

    private final boolean m(g0 g0Var) {
        return g0Var.l0() && s(g0Var);
    }

    private final boolean q(g0 g0Var) {
        d1.b bVarO;
        d1.a aVarZ;
        return g0Var.o0() == g0.g.f1675m || !((bVarO = g0Var.c0().o()) == null || (aVarZ = bVarO.z()) == null || !aVarZ.k());
    }

    private final boolean s(g0 g0Var) {
        do {
            if (g0Var.n0() == g0.g.f1677o && !g0Var.c0().b().z().k()) {
                g0 g0VarX0 = g0Var.x0();
                if ((g0VarX0 != null ? g0VarX0.e0() : null) != g0.e.f1667m) {
                    return false;
                }
            }
            g0Var = g0Var.x0();
            if (g0Var == null) {
                return false;
            }
        } while (!g0Var.v());
        return true;
    }

    private final boolean t(g0 g0Var) {
        return g0Var.n0() == g0.g.f1675m || g0Var.c0().b().z().k();
    }

    private final boolean w(g0 g0Var, boolean z4) {
        return z4 ? g0Var.g0() : g0Var.l0();
    }

    private final void y(g0 g0Var, boolean z4) {
        if (w(g0Var, z4)) {
            z(g0Var, z4, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean z(g0 g0Var, boolean z4, boolean z5) {
        y1.b bVar;
        boolean zG;
        g0 g0VarX0;
        if (g0Var.x()) {
            return false;
        }
        if (!g0Var.v() && !g0Var.T0() && !m(g0Var) && !v3.n.a(g0Var.U0(), Boolean.TRUE) && !l(g0Var) && !g0Var.J()) {
            return false;
        }
        if (g0Var == this.f1797a) {
            bVar = this.f1805i;
            v3.n.b(bVar);
        } else {
            bVar = null;
        }
        if (z4) {
            zG = g0Var.g0() ? g(g0Var, bVar) : false;
            if (z5 && ((zG || g0Var.f0()) && v3.n.a(g0Var.U0(), Boolean.TRUE))) {
                g0Var.Y0();
            }
        } else {
            boolean zH = g0Var.l0() ? h(g0Var, bVar) : false;
            if (z5 && g0Var.d0() && (g0Var == this.f1797a || ((g0VarX0 = g0Var.x0()) != null && g0VarX0.v() && g0Var.T0()))) {
                if (g0Var == this.f1797a) {
                    g0Var.j1(0, 0);
                } else {
                    g0Var.p1();
                }
                this.f1801e.d(g0Var);
                k0.b(g0Var).getRectManager().j(g0Var);
                n0 n0Var = this.f1806j;
                if (n0Var != null) {
                    n0Var.a();
                }
            }
            zG = zH;
        }
        i();
        return zG;
    }

    public final boolean C(g0 g0Var, boolean z4) {
        int i5 = b.f1810a[g0Var.e0().ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4 && i5 != 5) {
                        throw new i3.l();
                    }
                }
            }
            if ((g0Var.g0() || g0Var.f0()) && !z4) {
                n0 n0Var = this.f1806j;
                if (n0Var != null) {
                    n0Var.a();
                }
                return false;
            }
            g0Var.a1();
            g0Var.Z0();
            if (g0Var.x()) {
                return false;
            }
            g0 g0VarX0 = g0Var.x0();
            if (v3.n.a(g0Var.U0(), Boolean.TRUE) && ((g0VarX0 == null || !g0VarX0.g0()) && (g0VarX0 == null || !g0VarX0.f0()))) {
                this.f1798b.d(g0Var, y.f1854n);
            } else if (g0Var.v() && ((g0VarX0 == null || !g0VarX0.d0()) && (g0VarX0 == null || !g0VarX0.l0()))) {
                this.f1798b.d(g0Var, y.f1856p);
            }
            return !this.f1800d;
        }
        n0 n0Var2 = this.f1806j;
        if (n0Var2 != null) {
            n0Var2.a();
        }
        return false;
    }

    public final boolean D(g0 g0Var, boolean z4) {
        g0 g0VarX0;
        g0 g0VarX02;
        if (!(g0Var.i0() != null)) {
            a1.a.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i5 = b.f1810a[g0Var.e0().ordinal()];
        if (i5 != 1) {
            if (i5 != 2 && i5 != 3 && i5 != 4) {
                if (i5 != 5) {
                    throw new i3.l();
                }
                if (g0Var.g0() && !z4) {
                    return false;
                }
                g0Var.b1();
                g0Var.c1();
                if (g0Var.x()) {
                    return false;
                }
                if ((v3.n.a(g0Var.U0(), Boolean.TRUE) || l(g0Var)) && ((g0VarX0 = g0Var.x0()) == null || !g0VarX0.g0())) {
                    this.f1798b.d(g0Var, y.f1853m);
                } else if ((g0Var.v() || m(g0Var)) && ((g0VarX02 = g0Var.x0()) == null || !g0VarX02.l0())) {
                    this.f1798b.d(g0Var, y.f1855o);
                }
                return !this.f1800d;
            }
            this.f1804h.b(new a(g0Var, true, z4));
            n0 n0Var = this.f1806j;
            if (n0Var != null) {
                n0Var.a();
            }
        }
        return false;
    }

    public final void E(g0 g0Var) {
        this.f1801e.d(g0Var);
    }

    public final boolean F(g0 g0Var, boolean z4) {
        int i5 = b.f1810a[g0Var.e0().ordinal()];
        if (i5 == 1 || i5 == 2 || i5 == 3 || i5 == 4) {
            n0 n0Var = this.f1806j;
            if (n0Var != null) {
                n0Var.a();
            }
            return false;
        }
        if (i5 != 5) {
            throw new i3.l();
        }
        g0 g0VarX0 = g0Var.x0();
        boolean z5 = g0VarX0 == null || g0VarX0.v();
        if (!z4 && (g0Var.l0() || (g0Var.d0() && g0Var.v() == z5 && g0Var.v() == g0Var.T0()))) {
            n0 n0Var2 = this.f1806j;
            if (n0Var2 != null) {
                n0Var2.a();
            }
            return false;
        }
        g0Var.Z0();
        if (!g0Var.x() && g0Var.T0() && z5) {
            if ((g0VarX0 == null || !g0VarX0.d0()) && (g0VarX0 == null || !g0VarX0.l0())) {
                this.f1798b.d(g0Var, y.f1856p);
            }
            if (!this.f1800d) {
                return true;
            }
        }
        return false;
    }

    public final boolean G(g0 g0Var, boolean z4) {
        int i5 = b.f1810a[g0Var.e0().ordinal()];
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3 && i5 != 4) {
                if (i5 != 5) {
                    throw new i3.l();
                }
                if (g0Var.l0() && !z4) {
                    return false;
                }
                g0Var.c1();
                if (g0Var.x()) {
                    return false;
                }
                if (!g0Var.v() && !m(g0Var)) {
                    return false;
                }
                g0 g0VarX0 = g0Var.x0();
                if (g0VarX0 == null || !g0VarX0.l0()) {
                    this.f1798b.d(g0Var, y.f1855o);
                }
                return !this.f1800d;
            }
            this.f1804h.b(new a(g0Var, false, z4));
            n0 n0Var = this.f1806j;
            if (n0Var != null) {
                n0Var.a();
            }
        }
        return false;
    }

    public final void J(long j5) {
        y1.b bVar = this.f1805i;
        if (bVar == null ? false : y1.b.f(bVar.q(), j5)) {
            return;
        }
        if (this.f1799c) {
            a1.a.a("updateRootConstraints called while measuring");
        }
        this.f1805i = y1.b.a(j5);
        if (this.f1797a.i0() != null) {
            this.f1797a.b1();
        }
        this.f1797a.c1();
        o oVar = this.f1798b;
        g0 g0Var = this.f1797a;
        oVar.d(g0Var, g0Var.i0() != null ? y.f1853m : y.f1855o);
    }

    public final void e(boolean z4) {
        if (z4) {
            this.f1801e.e(this.f1797a);
        }
        if (this.f1801e.c()) {
            this.f1801e.a();
        }
    }

    public final void j(g0 g0Var, boolean z4) {
        if (!this.f1799c) {
            a1.a.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (w(g0Var, z4)) {
            a1.a.a("node not yet measured");
        }
        k(g0Var, z4);
    }

    public final boolean n() {
        return this.f1799c;
    }

    public final boolean o() {
        return this.f1798b.i();
    }

    public final boolean p() {
        return this.f1801e.c();
    }

    public final long r() {
        if (!this.f1799c) {
            a1.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return this.f1803g;
    }

    public final boolean u(u3.a aVar) {
        boolean z4;
        g0 g0VarD;
        boolean z5;
        boolean z6;
        if (!this.f1797a.w()) {
            a1.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!this.f1797a.v()) {
            a1.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f1799c) {
            a1.a.a("performMeasureAndLayout called during measure layout");
        }
        boolean z7 = false;
        if (this.f1805i != null) {
            this.f1799c = true;
            this.f1800d = true;
            try {
                if (this.f1798b.i()) {
                    o oVar = this.f1798b;
                    z4 = false;
                    while (true) {
                        if (!oVar.f1741a.c()) {
                            g0VarD = oVar.f1741a.d();
                            z6 = g0VarD.i0() != null;
                            z5 = false;
                        } else if (!oVar.f1742b.c()) {
                            g0VarD = oVar.f1742b.d();
                            z6 = g0VarD.i0() != null;
                            z5 = true;
                        } else {
                            if (oVar.f1743c.c()) {
                                break;
                            }
                            g0VarD = oVar.f1743c.d();
                            z5 = true;
                            z6 = false;
                        }
                        boolean z8 = z(g0VarD, z6, z5);
                        if (!z5) {
                            if (g0VarD.f0()) {
                                this.f1798b.d(g0VarD, y.f1854n);
                            }
                            if (g0VarD.d0()) {
                                this.f1798b.d(g0VarD, y.f1856p);
                            }
                        }
                        if (g0VarD == this.f1797a && z8) {
                            z4 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    z4 = false;
                }
                this.f1799c = false;
                this.f1800d = false;
                n0 n0Var = this.f1806j;
                if (n0Var != null) {
                    n0Var.a();
                }
                z7 = z4;
            } finally {
            }
        }
        d();
        return z7;
    }

    public final void v() {
        if (this.f1798b.i()) {
            if (!this.f1797a.w()) {
                a1.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!this.f1797a.v()) {
                a1.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f1799c) {
                a1.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.f1805i != null) {
                this.f1799c = true;
                this.f1800d = false;
                try {
                    if (this.f1798b.g()) {
                        if (this.f1797a.i0() != null) {
                            B(this.f1797a, true);
                        } else {
                            A(this.f1797a);
                        }
                    }
                    B(this.f1797a, false);
                    this.f1799c = false;
                    this.f1800d = false;
                    n0 n0Var = this.f1806j;
                    if (n0Var != null) {
                        n0Var.a();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.f1799c = false;
                        this.f1800d = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final void x(g0 g0Var) {
        this.f1798b.j(g0Var);
        this.f1801e.f(g0Var);
    }

    public final void I(s1.a aVar) {
    }
}
