package d1;

import androidx.compose.ui.layout.l;
import d1.g0;
import java.util.List;
import java.util.Map;
import y1.m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class t0 extends androidx.compose.ui.layout.l implements b1.o, d1.b, v0 {
    private u3.l A;
    private s0.c B;
    private float C;
    private boolean D;
    private Object E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private final d1.a K;
    private final x.c L;
    private boolean M;
    private boolean N;
    private long O;
    private final u3.a P;
    private final u3.a Q;
    private float R;
    private boolean S;
    private u3.l T;
    private s0.c U;
    private long V;
    private float W;
    private final u3.a X;
    private boolean Y;
    private boolean Z;

    /* renamed from: r, reason: collision with root package name */
    private final l0 f1811r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1812s;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1815v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1816w;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1818y;

    /* renamed from: z, reason: collision with root package name */
    private long f1819z;

    /* renamed from: t, reason: collision with root package name */
    private int f1813t = Integer.MAX_VALUE;

    /* renamed from: u, reason: collision with root package name */
    private int f1814u = Integer.MAX_VALUE;

    /* renamed from: x, reason: collision with root package name */
    private g0.g f1817x = g0.g.f1677o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1820a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1821b;

        static {
            int[] iArr = new int[g0.e.values().length];
            try {
                iArr[g0.e.f1667m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g0.e.f1669o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1820a = iArr;
            int[] iArr2 = new int[g0.g.values().length];
            try {
                iArr2[g0.g.f1675m.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[g0.g.f1676n.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f1821b = iArr2;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            public static final a f1823n = new a();

            a() {
                super(1);
            }

            public final void c(d1.b bVar) {
                bVar.z().t(false);
            }

            @Override // u3.l
            public /* bridge */ /* synthetic */ Object i(Object obj) {
                c((d1.b) obj);
                return i3.x.f2830a;
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: d1.t0$b$b, reason: collision with other inner class name */
        static final class C0029b extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            public static final C0029b f1824n = new C0029b();

            C0029b() {
                super(1);
            }

            public final void c(d1.b bVar) {
                bVar.z().q(bVar.z().l());
            }

            @Override // u3.l
            public /* bridge */ /* synthetic */ Object i(Object obj) {
                c((d1.b) obj);
                return i3.x.f2830a;
            }
        }

        b() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            t0.this.Z0();
            t0.this.b0(a.f1823n);
            t0.this.Q().f1().A();
            t0.this.Y0();
            t0.this.b0(C0029b.f1824n);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.a {
        c() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            t0.this.j1().F(t0.this.O);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.a {
        d() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            l.a placementScope;
            a1 a1VarI2 = t0.this.j1().i2();
            if (a1VarI2 == null || (placementScope = a1VarI2.h1()) == null) {
                placementScope = k0.b(t0.this.d1()).getPlacementScope();
            }
            l.a aVar = placementScope;
            t0 t0Var = t0.this;
            u3.l lVar = t0Var.T;
            s0.c cVar = t0Var.U;
            if (cVar != null) {
                aVar.d0(t0Var.j1(), t0Var.V, cVar, t0Var.W);
            } else if (lVar == null) {
                aVar.M(t0Var.j1(), t0Var.V, t0Var.W);
            } else {
                aVar.c0(t0Var.j1(), t0Var.V, t0Var.W, lVar);
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final e f1827n = new e();

        e() {
            super(1);
        }

        public final void c(d1.b bVar) {
            bVar.z().u(false);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((d1.b) obj);
            return i3.x.f2830a;
        }
    }

    public t0(l0 l0Var) {
        this.f1811r = l0Var;
        m.a aVar = y1.m.f6131b;
        this.f1819z = aVar.b();
        this.D = true;
        this.K = new h0(this);
        this.L = new x.c(new t0[16], 0);
        this.M = true;
        this.O = y1.c.b(0, 0, 0, 0, 15, null);
        this.P = new c();
        this.Q = new b();
        this.V = aVar.b();
        this.X = new d();
    }

    private final void A1(long j5, float f5, u3.l lVar, s0.c cVar) {
        if (d1().x()) {
            a1.a.a("place is called on a deactivated node");
        }
        F1(g0.e.f1669o);
        this.f1819z = j5;
        this.C = f5;
        this.A = lVar;
        this.B = cVar;
        this.S = false;
        k1 k1VarB = k0.b(d1());
        if (this.I || !v()) {
            z().r(false);
            this.f1811r.N(false);
            this.T = lVar;
            this.V = j5;
            this.W = f5;
            this.U = cVar;
            k1VarB.getSnapshotObserver().b(d1(), false, this.X);
        } else {
            j1().H2(j5, f5, lVar, cVar);
            y1();
        }
        F1(g0.e.f1671q);
        this.f1816w = true;
    }

    private final void B1(long j5, float f5, u3.l lVar, s0.c cVar) throws Throwable {
        l.a placementScope;
        g0 g0VarD1 = d1();
        boolean z4 = true;
        try {
            this.G = true;
            if (!y1.m.f(j5, this.f1819z) || this.Y) {
                if (this.f1811r.e() || this.f1811r.f() || this.Y) {
                    this.I = true;
                    this.Y = false;
                }
                v1();
            }
            r0 r0VarG1 = g1();
            if (r0VarG1 != null && r0VarG1.i1()) {
                a1 a1VarI2 = j1().i2();
                if (a1VarI2 == null || (placementScope = a1VarI2.h1()) == null) {
                    placementScope = k0.b(d1()).getPlacementScope();
                }
                l.a aVar = placementScope;
                r0 r0VarG12 = g1();
                v3.n.b(r0VarG12);
                g0 g0VarX0 = d1().x0();
                if (g0VarX0 != null) {
                    g0VarX0.c0().X(0);
                }
                r0VarG12.F1(Integer.MAX_VALUE);
                l.a.L(aVar, r0VarG12, y1.m.g(j5), y1.m.h(j5), 0.0f, 4, null);
            }
            r0 r0VarG13 = g1();
            if (r0VarG13 == null || r0VarG13.k1()) {
                z4 = false;
            }
            if (z4) {
                a1.a.b("Error: Placement happened before lookahead.");
            }
            A1(j5, f5, lVar, cVar);
            i3.x xVar = i3.x.f2830a;
        } catch (Throwable th) {
            g0VarD1.B1(th);
            throw new i3.f();
        }
    }

    private final void J1(g0 g0Var) {
        g0.g gVar;
        g0 g0VarX0 = g0Var.x0();
        if (g0VarX0 == null) {
            this.f1817x = g0.g.f1677o;
            return;
        }
        if (!(this.f1817x == g0.g.f1677o || g0Var.L())) {
            a1.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i5 = a.f1820a[g0VarX0.e0().ordinal()];
        if (i5 == 1) {
            gVar = g0.g.f1675m;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + g0VarX0.e0());
            }
            gVar = g0.g.f1676n;
        }
        this.f1817x = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        g0 g0VarD1 = d1();
        x.c cVarF0 = g0VarD1.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (g0Var.k0().f1813t != g0Var.y0()) {
                g0VarD1.i1();
                g0VarD1.L0();
                if (g0Var.y0() == Integer.MAX_VALUE) {
                    if (g0Var.c0().h()) {
                        r0 r0VarH0 = g0Var.h0();
                        v3.n.b(r0VarH0);
                        r0VarH0.o1(false);
                    }
                    g0Var.k0().u1();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z0() {
        this.f1811r.Y(0);
        x.c cVarF0 = d1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            t0 t0VarK0 = ((g0) objArr[i5]).k0();
            t0VarK0.f1813t = t0VarK0.f1814u;
            t0VarK0.f1814u = Integer.MAX_VALUE;
            t0VarK0.G = false;
            if (t0VarK0.f1817x == g0.g.f1676n) {
                t0VarK0.f1817x = g0.g.f1677o;
            }
        }
    }

    private final r0 g1() {
        return this.f1811r.u();
    }

    private final void t1() {
        boolean zV = v();
        H1(true);
        g0 g0VarD1 = d1();
        if (!zV) {
            g0VarD1.X().B2();
            if (g0VarD1.l0()) {
                g0.x1(g0VarD1, true, false, false, 6, null);
            } else if (g0VarD1.g0()) {
                g0.t1(g0VarD1, true, false, false, 6, null);
            }
        }
        a1 a1VarH2 = g0VarD1.X().h2();
        for (a1 a1VarT0 = g0VarD1.t0(); !v3.n.a(a1VarT0, a1VarH2) && a1VarT0 != null; a1VarT0 = a1VarT0.h2()) {
            if (a1VarT0.Y1()) {
                a1VarT0.r2();
            }
        }
        x.c cVarF0 = g0VarD1.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (g0Var.y0() != Integer.MAX_VALUE) {
                g0Var.k0().t1();
                g0VarD1.y1(g0Var);
            }
        }
    }

    private final void u1() {
        if (v()) {
            H1(false);
            g0 g0VarD1 = d1();
            a1 a1VarH2 = g0VarD1.X().h2();
            for (a1 a1VarT0 = g0VarD1.t0(); !v3.n.a(a1VarT0, a1VarH2) && a1VarT0 != null; a1VarT0 = a1VarT0.h2()) {
                a1VarT0.D2();
                a1VarT0.K2();
            }
            x.c cVarF0 = d1().F0();
            Object[] objArr = cVarF0.f5856m;
            int iK = cVarF0.k();
            for (int i5 = 0; i5 < iK; i5++) {
                ((g0) objArr[i5]).k0().u1();
            }
        }
    }

    private final void w1() {
        x.c cVarF0 = d1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (g0Var.l0() && g0Var.n0() == g0.g.f1675m && g0.m1(g0Var, null, 1, null)) {
                g0.x1(d1(), false, false, false, 7, null);
            }
        }
    }

    @Override // androidx.compose.ui.layout.l
    public int A0() {
        return j1().A0();
    }

    public final boolean C1(long j5) throws Throwable {
        g0 g0VarD1 = d1();
        try {
            if (d1().x()) {
                a1.a.a("measure is called on a deactivated node");
            }
            k1 k1VarB = k0.b(d1());
            g0 g0VarX0 = d1().x0();
            boolean z4 = true;
            d1().C1(d1().L() || (g0VarX0 != null && g0VarX0.L()));
            if (!d1().l0() && y1.b.f(B0(), j5)) {
                k1.E(k1VarB, d1(), false, 2, null);
                d1().A1();
                return false;
            }
            z().s(false);
            b0(e.f1827n);
            this.f1815v = true;
            long jD0 = j1().d0();
            N0(j5);
            z1(j5);
            if (y1.q.e(j1().d0(), jD0) && j1().C0() == C0() && j1().s0() == s0()) {
                z4 = false;
            }
            L0(y1.q.c((j1().s0() & 4294967295L) | (j1().C0() << 32)));
            return z4;
        } catch (Throwable th) {
            g0VarD1.B1(th);
            throw new i3.f();
        }
    }

    public final void D1() {
        t0 t0Var;
        g0 g0VarX0;
        try {
            this.f1812s = true;
            if (!this.f1816w) {
                a1.a.b("replace called on unplaced item");
            }
            boolean zV = v();
            t0Var = this;
            try {
                t0Var.A1(this.f1819z, this.C, this.A, this.B);
                if (zV && !t0Var.S && (g0VarX0 = d1().x0()) != null) {
                    g0.v1(g0VarX0, false, 1, null);
                }
            } catch (Throwable th) {
                th = th;
                try {
                    d1().B1(th);
                    throw new i3.f();
                } finally {
                    t0Var.f1812s = false;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            t0Var = this;
        }
    }

    public final void E1(boolean z4) {
        this.M = z4;
    }

    @Override // b1.o
    public androidx.compose.ui.layout.l F(long j5) throws Throwable {
        g0.g gVarA0 = d1().a0();
        g0.g gVar = g0.g.f1677o;
        if (gVarA0 == gVar) {
            d1().B();
        }
        if (m0.a(d1())) {
            r0 r0VarG1 = g1();
            v3.n.b(r0VarG1);
            r0VarG1.E1(gVar);
            r0VarG1.F(j5);
        }
        J1(d1());
        C1(j5);
        return this;
    }

    public final void F1(g0.e eVar) {
        this.f1811r.R(eVar);
    }

    @Override // d1.b
    public Map G() {
        if (!this.f1818y) {
            if (f1() == g0.e.f1667m) {
                z().s(true);
                if (z().g()) {
                    r1();
                }
            } else {
                z().r(true);
            }
        }
        Q().t1(true);
        X();
        Q().t1(false);
        return z().h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l
    public void G0(long j5, float f5, s0.c cVar) throws Throwable {
        B1(j5, f5, null, cVar);
    }

    public final void G1(g0.g gVar) {
        this.f1817x = gVar;
    }

    public void H1(boolean z4) {
        this.F = z4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l
    public void I0(long j5, float f5, u3.l lVar) throws Throwable {
        B1(j5, f5, lVar, null);
    }

    public void I1(boolean z4) {
        this.Z = z4;
    }

    @Override // b1.g
    public Object K() {
        return this.E;
    }

    public final boolean K1() {
        if ((K() == null && j1().K() == null) || !this.D) {
            return false;
        }
        this.D = false;
        this.E = j1().K();
        return true;
    }

    @Override // d1.v0
    public void N(boolean z4) {
        if (z4 != j1().m1()) {
            j1().s1(z4);
            this.Y = true;
        }
        I1(z4);
    }

    @Override // d1.b
    public a1 Q() {
        return d1().X();
    }

    @Override // d1.b
    public d1.b W() {
        l0 l0VarC0;
        g0 g0VarX0 = d1().x0();
        if (g0VarX0 == null || (l0VarC0 = g0VarX0.c0()) == null) {
            return null;
        }
        return l0VarC0.b();
    }

    @Override // d1.b
    public void X() {
        this.N = true;
        z().o();
        if (this.I) {
            w1();
        }
        if (this.J || (!this.f1818y && !Q().n1() && this.I)) {
            this.I = false;
            g0.e eVarF1 = f1();
            F1(g0.e.f1669o);
            this.f1811r.O(false);
            g0 g0VarD1 = d1();
            k0.b(g0VarD1).getSnapshotObserver().d(g0VarD1, false, this.Q);
            F1(eVarF1);
            if (Q().n1() && this.f1811r.f()) {
                requestLayout();
            }
            this.J = false;
        }
        if (z().l()) {
            z().q(true);
        }
        if (z().g() && z().k()) {
            z().n();
        }
        this.N = false;
    }

    public final List a1() {
        d1().O1();
        if (!this.M) {
            return this.L.g();
        }
        g0 g0VarD1 = d1();
        x.c cVar = this.L;
        x.c cVarF0 = g0VarD1.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (cVar.k() <= i5) {
                cVar.b(g0Var.c0().v());
            } else {
                cVar.t(i5, g0Var.c0().v());
            }
        }
        cVar.q(g0VarD1.O().size(), cVar.k());
        this.M = false;
        return this.L.g();
    }

    @Override // d1.b
    public void b0(u3.l lVar) {
        x.c cVarF0 = d1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            lVar.i(((g0) objArr[i5]).c0().b());
        }
    }

    public final y1.b b1() {
        if (this.f1815v) {
            return y1.b.a(B0());
        }
        return null;
    }

    public final boolean c1() {
        return this.N;
    }

    public final g0 d1() {
        return this.f1811r.l();
    }

    public final boolean e1() {
        return this.I;
    }

    public final g0.e f1() {
        return this.f1811r.n();
    }

    public final boolean h1() {
        return this.H;
    }

    @Override // d1.b
    public void i0() {
        g0.x1(d1(), false, false, false, 7, null);
    }

    public final g0.g i1() {
        return this.f1817x;
    }

    public final a1 j1() {
        return this.f1811r.z();
    }

    public final int k1() {
        return this.f1814u;
    }

    public final boolean l1() {
        return this.f1816w;
    }

    public final float m1() {
        return this.R;
    }

    public final void n1(boolean z4) {
        g0 g0Var;
        g0 g0VarX0 = d1().x0();
        g0.g gVarA0 = d1().a0();
        if (g0VarX0 == null || gVarA0 == g0.g.f1677o) {
            return;
        }
        do {
            g0Var = g0VarX0;
            if (g0Var.a0() != gVarA0) {
                break;
            } else {
                g0VarX0 = g0Var.x0();
            }
        } while (g0VarX0 != null);
        int i5 = a.f1821b[gVarA0.ordinal()];
        if (i5 == 1) {
            g0.x1(g0Var, z4, false, false, 6, null);
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            g0Var.u1(z4);
        }
    }

    public final void o1() {
        this.D = true;
    }

    public final boolean p1() {
        return this.G;
    }

    public final void q1() {
        this.f1811r.P(true);
    }

    public final void r1() {
        this.I = true;
        this.J = true;
    }

    @Override // d1.b
    public void requestLayout() {
        g0.v1(d1(), false, 1, null);
    }

    public final void s1() {
        this.H = true;
    }

    @Override // androidx.compose.ui.layout.l
    public int u0() {
        return j1().u0();
    }

    @Override // d1.b
    public boolean v() {
        return this.F;
    }

    public final void v1() {
        if (this.f1811r.c() > 0) {
            x.c cVarF0 = d1().F0();
            Object[] objArr = cVarF0.f5856m;
            int iK = cVarF0.k();
            for (int i5 = 0; i5 < iK; i5++) {
                g0 g0Var = (g0) objArr[i5];
                l0 l0VarC0 = g0Var.c0();
                if ((l0VarC0.f() || l0VarC0.e()) && !l0VarC0.m()) {
                    g0.v1(g0Var, false, 1, null);
                }
                l0VarC0.v().v1();
            }
        }
    }

    public final void x1() {
        this.f1814u = Integer.MAX_VALUE;
        this.f1813t = Integer.MAX_VALUE;
        H1(false);
    }

    public final void y1() {
        this.S = true;
        g0 g0VarX0 = d1().x0();
        float fJ2 = Q().j2();
        g0 g0VarD1 = d1();
        a1 a1VarT0 = g0VarD1.t0();
        a1 a1VarX = g0VarD1.X();
        while (a1VarT0 != a1VarX) {
            v3.n.c(a1VarT0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            c0 c0Var = (c0) a1VarT0;
            fJ2 += c0Var.j2();
            a1VarT0 = c0Var.h2();
        }
        if (fJ2 != this.R) {
            this.R = fJ2;
            if (g0VarX0 != null) {
                g0VarX0.i1();
            }
            if (g0VarX0 != null) {
                g0VarX0.L0();
            }
        }
        if (v()) {
            d1().X().B2();
        } else {
            if (g0VarX0 != null) {
                g0VarX0.L0();
            }
            t1();
            if (this.f1812s && g0VarX0 != null) {
                g0.v1(g0VarX0, false, 1, null);
            }
        }
        if (g0VarX0 == null) {
            this.f1814u = 0;
        } else if (!this.f1812s && g0VarX0.e0() == g0.e.f1669o) {
            if (!(this.f1814u == Integer.MAX_VALUE)) {
                a1.a.b("Place was called on a node which was placed already");
            }
            this.f1814u = g0VarX0.c0().y();
            l0 l0VarC0 = g0VarX0.c0();
            l0VarC0.Y(l0VarC0.y() + 1);
        }
        X();
    }

    @Override // d1.b
    public d1.a z() {
        return this.K;
    }

    public final void z1(long j5) {
        g0.e eVarF1 = f1();
        g0.e eVar = g0.e.f1671q;
        if (!(eVarF1 == eVar)) {
            a1.a.b("layout state is not idle before measure starts");
        }
        this.O = j5;
        g0.e eVar2 = g0.e.f1667m;
        F1(eVar2);
        this.H = false;
        k0.b(d1()).getSnapshotObserver().f(d1(), false, this.P);
        if (f1() == eVar2) {
            r1();
            F1(eVar);
        }
    }
}
