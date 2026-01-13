package d1;

import f0.l;
import i0.k;
import x0.f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a1 extends p0 implements b1.o, b1.i, l1 {

    /* renamed from: a0, reason: collision with root package name */
    public static final e f1571a0 = new e(null);

    /* renamed from: b0, reason: collision with root package name */
    private static final u3.l f1572b0 = d.f1580n;

    /* renamed from: c0, reason: collision with root package name */
    private static final u3.l f1573c0 = c.f1579n;

    /* renamed from: d0, reason: collision with root package name */
    private static final androidx.compose.ui.graphics.g f1574d0 = new androidx.compose.ui.graphics.g();

    /* renamed from: e0, reason: collision with root package name */
    private static final z f1575e0 = new z();

    /* renamed from: f0, reason: collision with root package name */
    private static final float[] f1576f0 = p0.g1.c(null, 1, null);

    /* renamed from: g0, reason: collision with root package name */
    private static final f f1577g0 = new a();

    /* renamed from: h0, reason: collision with root package name */
    private static final f f1578h0 = new b();
    private final g0 C;
    private boolean D;
    private boolean E;
    private a1 F;
    private a1 G;
    private boolean H;
    private boolean I;
    private u3.l J;
    private b1.q N;
    private i.i0 O;
    private float Q;
    private o0.d R;
    private z S;
    private s0.c T;
    private p0.q0 U;
    private u3.p V;
    private boolean X;
    private j1 Y;
    private s0.c Z;
    private y1.d K = e1().Q();
    private y1.s L = e1().getLayoutDirection();
    private float M = 0.8f;
    private long P = y1.m.f6131b.b();
    private final u3.a W = new i();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements f {
        a() {
        }

        @Override // d1.a1.f
        public int a() {
            return c1.a(16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [i0.k$c] */
        /* JADX WARN: Type inference failed for: r10v1, types: [i0.k$c] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [i0.k$c] */
        /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [x.c] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6, types: [x.c] */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // d1.a1.f
        public boolean b(k.c cVar) {
            int iA = c1.a(16);
            ?? cVar2 = 0;
            while (cVar != 0) {
                if (cVar instanceof q1) {
                    if (((q1) cVar).I0()) {
                        return true;
                    }
                } else if ((cVar.X0() & iA) != 0 && (cVar instanceof d1.l)) {
                    k.c cVarX1 = cVar.x1();
                    int i5 = 0;
                    cVar2 = cVar2;
                    cVar = cVar;
                    while (cVarX1 != null) {
                        if ((cVarX1.X0() & iA) != 0) {
                            i5++;
                            cVar2 = cVar2;
                            if (i5 == 1) {
                                cVar = cVarX1;
                            } else {
                                if (cVar2 == 0) {
                                    cVar2 = new x.c(new k.c[16], 0);
                                }
                                if (cVar != 0) {
                                    cVar2.b(cVar);
                                    cVar = 0;
                                }
                                cVar2.b(cVarX1);
                            }
                        }
                        cVarX1 = cVarX1.T0();
                        cVar2 = cVar2;
                        cVar = cVar;
                    }
                    if (i5 == 1) {
                    }
                }
                cVar = d1.k.h(cVar2);
            }
            return false;
        }

        @Override // d1.a1.f
        public void c(g0 g0Var, long j5, u uVar, int i5, boolean z4) {
            g0Var.G0(j5, uVar, i5, z4);
        }

        @Override // d1.a1.f
        public boolean d(g0 g0Var) {
            return true;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements f {
        b() {
        }

        @Override // d1.a1.f
        public int a() {
            return c1.a(8);
        }

        @Override // d1.a1.f
        public boolean b(k.c cVar) {
            return false;
        }

        @Override // d1.a1.f
        public void c(g0 g0Var, long j5, u uVar, int i5, boolean z4) {
            g0Var.I0(j5, uVar, i5, z4);
        }

        @Override // d1.a1.f
        public boolean d(g0 g0Var) {
            k1.k kVarC = g0Var.c();
            boolean z4 = false;
            if (kVarC != null && kVarC.o()) {
                z4 = true;
            }
            return !z4;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final c f1579n = new c();

        c() {
            super(1);
        }

        public final void c(a1 a1Var) {
            j1 j1VarA2 = a1Var.a2();
            if (j1VarA2 != null) {
                j1VarA2.invalidate();
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((a1) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final d f1580n = new d();

        d() {
            super(1);
        }

        public final void c(a1 a1Var) {
            if (a1Var.T() && a1.Z2(a1Var, false, 1, null)) {
                g0 g0VarE1 = a1Var.e1();
                l0 l0VarC0 = g0VarE1.c0();
                if (l0VarC0.c() > 0) {
                    if (l0VarC0.e() || l0VarC0.f()) {
                        g0.v1(g0VarE1, false, 1, null);
                    }
                    l0VarC0.v().v1();
                }
                g0VarE1.f1();
                k1 k1VarB = k0.b(g0VarE1);
                l1.b rectManager = k1VarB.getRectManager();
                if (a1Var == g0VarE1.t0()) {
                    rectManager.l(g0VarE1, false);
                    rectManager.j(g0VarE1);
                } else {
                    rectManager.k(g0VarE1);
                }
                if (g0VarE1.U() > 0) {
                    k1VarB.B(g0VarE1);
                }
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((a1) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class e {
        public /* synthetic */ e(v3.h hVar) {
            this();
        }

        public final f a() {
            return a1.f1577g0;
        }

        public final f b() {
            return a1.f1578h0;
        }

        private e() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface f {
        int a();

        boolean b(k.c cVar);

        void c(g0 g0Var, long j5, u uVar, int i5, boolean z4);

        boolean d(g0 g0Var);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class g extends v3.o implements u3.p {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.a f1582o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(u3.a aVar) {
            super(2);
            this.f1582o = aVar;
        }

        public final void c(p0.q0 q0Var, s0.c cVar) {
            if (!a1.this.e1().v()) {
                a1.this.X = true;
                return;
            }
            a1.this.U = q0Var;
            a1.this.T = cVar;
            a1.this.f2().h(a1.this, a1.f1573c0, this.f1582o);
            a1.this.X = false;
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((p0.q0) obj, (s0.c) obj2);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class h extends v3.o implements u3.a {
        h() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            a1 a1Var = a1.this;
            p0.q0 q0Var = a1Var.U;
            v3.n.b(q0Var);
            a1Var.P1(q0Var, a1.this.T);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class i extends v3.o implements u3.a {
        i() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            a1 a1VarI2 = a1.this.i2();
            if (a1VarI2 != null) {
                a1VarI2.r2();
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class j extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ k.c f1586o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ f f1587p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f1588q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ u f1589r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f1590s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ boolean f1591t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ float f1592u;

        /* renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f1593v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(k.c cVar, f fVar, long j5, u uVar, int i5, boolean z4, float f5, boolean z5) {
            super(0);
            this.f1586o = cVar;
            this.f1587p = fVar;
            this.f1588q = j5;
            this.f1589r = uVar;
            this.f1590s = i5;
            this.f1591t = z4;
            this.f1592u = f5;
            this.f1593v = z5;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            a1.this.E2(b1.d(this.f1586o, this.f1587p.a(), c1.a(2)), this.f1587p, this.f1588q, this.f1589r, this.f1590s, this.f1591t, this.f1592u, this.f1593v);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class k extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ k.c f1595o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ f f1596p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f1597q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ u f1598r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f1599s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ boolean f1600t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ float f1601u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(k.c cVar, f fVar, long j5, u uVar, int i5, boolean z4, float f5) {
            super(0);
            this.f1595o = cVar;
            this.f1596p = fVar;
            this.f1597q = j5;
            this.f1598r = uVar;
            this.f1599s = i5;
            this.f1600t = z4;
            this.f1601u = f5;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            a1.this.E2(b1.d(this.f1595o, this.f1596p.a(), c1.a(2)), this.f1596p, this.f1597q, this.f1598r, this.f1599s, this.f1600t, this.f1601u, false);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class l extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u3.l f1602n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(u3.l lVar) {
            super(0);
            this.f1602n = lVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            this.f1602n.i(a1.f1574d0);
            a1.f1574d0.d0();
        }
    }

    public a1(g0 g0Var) {
        this.C = g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E2(k.c cVar, f fVar, long j5, u uVar, int i5, boolean z4, float f5, boolean z5) {
        if (cVar == null) {
            q2(fVar, j5, uVar, i5, z4);
            return;
        }
        if (s2(cVar, j5, i5)) {
            uVar.p(cVar, z4, new j(cVar, fVar, j5, uVar, i5, z4, f5, z5));
        } else if (z5) {
            o2(cVar, fVar, j5, uVar, i5, z4, f5);
        } else {
            R2(cVar, fVar, j5, uVar, i5, z4, f5);
        }
    }

    private final void G2(long j5, float f5, u3.l lVar, s0.c cVar) {
        if (cVar != null) {
            if (!(lVar == null)) {
                a1.a.a("both ways to create layers shouldn't be used together");
            }
            if (this.Z != cVar) {
                this.Z = null;
                X2(this, null, false, 2, null);
                this.Z = cVar;
            }
            if (this.Y == null) {
                j1 j1VarO = k0.b(e1()).o(W1(), this.W, cVar);
                j1VarO.c(w0());
                j1VarO.f(j5);
                this.Y = j1VarO;
                e1().E1(true);
                this.W.a();
            }
        } else {
            if (this.Z != null) {
                this.Z = null;
                X2(this, null, false, 2, null);
            }
            X2(this, lVar, false, 2, null);
        }
        if (!y1.m.f(i1(), j5)) {
            k0.b(e1()).y(i0.j.f2745a.a());
            N2(j5);
            e1().c0().v().v1();
            j1 j1Var = this.Y;
            if (j1Var != null) {
                j1Var.f(j5);
            } else {
                a1 a1Var = this.G;
                if (a1Var != null) {
                    a1Var.r2();
                }
            }
            e1().f1();
            k1(this);
            k1 k1VarW0 = e1().w0();
            if (k1VarW0 != null) {
                k1VarW0.w(e1());
            }
        }
        this.Q = f5;
        if (!n1()) {
            Y0(f1());
        }
        if (this == e1().t0()) {
            k0.b(e1()).getRectManager().l(e1(), !e1().k0().l1());
        }
    }

    private final void J1(a1 a1Var, o0.d dVar, boolean z4) {
        if (a1Var == this) {
            return;
        }
        a1 a1Var2 = this.G;
        if (a1Var2 != null) {
            a1Var2.J1(a1Var, dVar, z4);
        }
        U1(dVar, z4);
    }

    public static /* synthetic */ void J2(a1 a1Var, o0.d dVar, boolean z4, boolean z5, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        a1Var.I2(dVar, z4, z5);
    }

    private final long K1(a1 a1Var, long j5, boolean z4) {
        if (a1Var == this) {
            return j5;
        }
        a1 a1Var2 = this.G;
        return (a1Var2 == null || v3.n.a(a1Var, a1Var2)) ? S1(j5, z4) : S1(a1Var2.K1(a1Var, j5, z4), z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P1(p0.q0 q0Var, s0.c cVar) {
        k.c cVarL2 = l2(c1.a(4));
        if (cVarL2 == null) {
            F2(q0Var, cVar);
        } else {
            e1().j0().d(q0Var, y1.r.c(d0()), this, cVarL2, cVar);
        }
    }

    private final void R2(k.c cVar, f fVar, long j5, u uVar, int i5, boolean z4, float f5) {
        if (cVar == null) {
            q2(fVar, j5, uVar, i5, z4);
        } else if (fVar.b(cVar)) {
            uVar.v(cVar, f5, z4, new k(cVar, fVar, j5, uVar, i5, z4, f5));
        } else {
            E2(b1.d(cVar, fVar.a(), c1.a(2)), fVar, j5, uVar, i5, z4, f5, false);
        }
    }

    private final a1 S2(b1.i iVar) {
        a1 a1VarA;
        b1.m mVar = iVar instanceof b1.m ? (b1.m) iVar : null;
        if (mVar != null && (a1VarA = mVar.a()) != null) {
            return a1VarA;
        }
        v3.n.c(iVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (a1) iVar;
    }

    public static /* synthetic */ long T1(a1 a1Var, long j5, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i5 & 2) != 0) {
            z4 = true;
        }
        return a1Var.S1(j5, z4);
    }

    private final void U1(o0.d dVar, boolean z4) {
        float fG = y1.m.g(i1());
        dVar.i(dVar.b() - fG);
        dVar.j(dVar.c() - fG);
        float fH = y1.m.h(i1());
        dVar.k(dVar.d() - fH);
        dVar.h(dVar.a() - fH);
        j1 j1Var = this.Y;
        if (j1Var != null) {
            j1Var.j(dVar, true);
            if (this.I && z4) {
                dVar.e(0.0f, 0.0f, (int) (d0() >> 32), (int) (d0() & 4294967295L));
                dVar.f();
            }
        }
    }

    public static /* synthetic */ long U2(a1 a1Var, long j5, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i5 & 2) != 0) {
            z4 = true;
        }
        return a1Var.T2(j5, z4);
    }

    private final u3.p W1() {
        u3.p pVar = this.V;
        if (pVar != null) {
            return pVar;
        }
        g gVar = new g(new h());
        this.V = gVar;
        return gVar;
    }

    public static /* synthetic */ void X2(a1 a1Var, u3.l lVar, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        a1Var.W2(lVar, z4);
    }

    private final boolean Y2(boolean z4) {
        k1 k1VarW0;
        if (this.Z != null) {
            return false;
        }
        j1 j1Var = this.Y;
        if (j1Var == null) {
            if (!(this.J == null)) {
                a1.a.b("null layer with a non-null layerBlock");
            }
            return false;
        }
        u3.l lVar = this.J;
        if (lVar == null) {
            a1.a.c("updateLayerParameters requires a non-null layerBlock");
            throw new i3.f();
        }
        androidx.compose.ui.graphics.g gVar = f1574d0;
        gVar.W();
        gVar.X(e1().Q());
        gVar.b0(e1().getLayoutDirection());
        gVar.c0(y1.r.c(d0()));
        f2().h(this, f1572b0, new l(lVar));
        z zVar = this.S;
        if (zVar == null) {
            zVar = new z();
            this.S = zVar;
        }
        z zVar2 = f1575e0;
        zVar2.b(zVar);
        zVar.a(gVar);
        j1Var.k(gVar);
        boolean z5 = this.I;
        this.I = gVar.z();
        this.M = gVar.d();
        boolean zC = zVar2.c(zVar);
        boolean z6 = !zC;
        if (z4 && ((!zC || z5 != this.I) && (k1VarW0 = e1().w0()) != null)) {
            k1VarW0.w(e1());
        }
        return z6;
    }

    static /* synthetic */ boolean Z2(a1 a1Var, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i5 & 1) != 0) {
            z4 = true;
        }
        return a1Var.Y2(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m1 f2() {
        return k0.b(e1()).getSnapshotObserver();
    }

    private final boolean k2(int i5) {
        k.c cVarM2 = m2(d1.i(i5));
        return cVarM2 != null && d1.k.f(cVarM2, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k.c m2(boolean z4) {
        k.c cVarG2;
        if (e1().t0() == this) {
            return e1().r0().k();
        }
        if (!z4) {
            a1 a1Var = this.G;
            if (a1Var != null) {
                return a1Var.g2();
            }
            return null;
        }
        a1 a1Var2 = this.G;
        if (a1Var2 == null || (cVarG2 = a1Var2.g2()) == null) {
            return null;
        }
        return cVarG2.T0();
    }

    private final void n2(k.c cVar, f fVar, long j5, u uVar, int i5, boolean z4) {
        if (cVar == null) {
            q2(fVar, j5, uVar, i5, z4);
            return;
        }
        int i6 = uVar.f1836o;
        uVar.u(uVar.f1836o + 1, uVar.size());
        uVar.f1836o++;
        uVar.f1834m.k(cVar);
        uVar.f1835n.d(v.a(-1.0f, z4, false));
        n2(b1.d(cVar, fVar.a(), c1.a(2)), fVar, j5, uVar, i5, z4);
        uVar.f1836o = i6;
    }

    private final void o2(k.c cVar, f fVar, long j5, u uVar, int i5, boolean z4, float f5) {
        if (cVar == null) {
            q2(fVar, j5, uVar, i5, z4);
            return;
        }
        int i6 = uVar.f1836o;
        uVar.u(uVar.f1836o + 1, uVar.size());
        uVar.f1836o++;
        uVar.f1834m.k(cVar);
        uVar.f1835n.d(v.a(f5, z4, false));
        E2(b1.d(cVar, fVar.a(), c1.a(2)), fVar, j5, uVar, i5, z4, f5, true);
        uVar.f1836o = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [x.c] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [x.c] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r9v0, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r9v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    private final boolean s2(k.c cVar, long j5, int i5) {
        if (cVar == 0) {
            return false;
        }
        f0.a aVar = x0.f0.f5905a;
        if (!x0.f0.g(i5, aVar.c()) && !x0.f0.g(i5, aVar.a())) {
            return false;
        }
        int iA = c1.a(16);
        ?? cVar2 = 0;
        while (cVar != 0) {
            if (cVar instanceof q1) {
                long jM = ((q1) cVar).M();
                int i6 = (int) (j5 >> 32);
                if (Float.intBitsToFloat(i6) >= (-z1.b(jM, getLayoutDirection())) && Float.intBitsToFloat(i6) < A0() + z1.c(jM, getLayoutDirection())) {
                    int i7 = (int) (j5 & 4294967295L);
                    if (Float.intBitsToFloat(i7) >= (-z1.h(jM)) && Float.intBitsToFloat(i7) < u0() + z1.e(jM)) {
                        return true;
                    }
                }
                return false;
            }
            if ((cVar.X0() & iA) != 0 && (cVar instanceof d1.l)) {
                k.c cVarX1 = cVar.x1();
                int i8 = 0;
                cVar2 = cVar2;
                cVar = cVar;
                while (cVarX1 != null) {
                    if ((cVarX1.X0() & iA) != 0) {
                        i8++;
                        cVar2 = cVar2;
                        if (i8 == 1) {
                            cVar = cVarX1;
                        } else {
                            if (cVar2 == 0) {
                                cVar2 = new x.c(new k.c[16], 0);
                            }
                            if (cVar != 0) {
                                cVar2.b(cVar);
                                cVar = 0;
                            }
                            cVar2.b(cVarX1);
                        }
                    }
                    cVarX1 = cVarX1.T0();
                    cVar2 = cVar2;
                    cVar = cVar;
                }
                if (i8 == 1) {
                }
            }
            cVar = d1.k.h(cVar2);
        }
        return false;
    }

    private final long v2(long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat < 0.0f ? -fIntBitsToFloat : fIntBitsToFloat - A0());
        return o0.f.e((Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j5 & 4294967295L)) < 0.0f ? -r6 : r6 - u0())) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r8v7, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [x.c] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void A2() {
        k.c cVarZ0;
        if (k2(c1.a(128))) {
            l.a aVar = f0.l.f2063e;
            f0.l lVarD = aVar.d();
            u3.l lVarG = lVarD != null ? lVarD.g() : null;
            f0.l lVarE = aVar.e(lVarD);
            try {
                int iA = c1.a(128);
                boolean zI = d1.i(iA);
                if (!zI) {
                    cVarZ0 = g2().Z0();
                    if (cVarZ0 == null) {
                    }
                    i3.x xVar = i3.x.f2830a;
                    aVar.l(lVarD, lVarE, lVarG);
                }
                cVarZ0 = g2();
                for (k.c cVarM2 = m2(zI); cVarM2 != null && (cVarM2.S0() & iA) != 0; cVarM2 = cVarM2.T0()) {
                    if ((cVarM2.X0() & iA) != 0) {
                        ?? cVar = 0;
                        d1.l lVarH = cVarM2;
                        while (lVarH != 0) {
                            if (lVarH instanceof a0) {
                                ((a0) lVarH).N(w0());
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar = cVar;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar = cVar;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar = cVar;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = d1.k.h(cVar);
                        }
                    }
                    if (cVarM2 == cVarZ0) {
                        break;
                    }
                }
                i3.x xVar2 = i3.x.f2830a;
                aVar.l(lVarD, lVarE, lVarG);
            } catch (Throwable th) {
                aVar.l(lVarD, lVarE, lVarG);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void B2() {
        int iA = c1.a(128);
        boolean zI = d1.i(iA);
        k.c cVarG2 = g2();
        if (!zI && (cVarG2 = cVarG2.Z0()) == null) {
            return;
        }
        for (k.c cVarM2 = m2(zI); cVarM2 != null && (cVarM2.S0() & iA) != 0; cVarM2 = cVarM2.T0()) {
            if ((cVarM2.X0() & iA) != 0) {
                d1.l lVarH = cVarM2;
                ?? cVar = 0;
                while (lVarH != 0) {
                    if (lVarH instanceof a0) {
                        ((a0) lVarH).b0(this);
                    } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                        k.c cVarX1 = lVarH.x1();
                        int i5 = 0;
                        lVarH = lVarH;
                        cVar = cVar;
                        while (cVarX1 != null) {
                            if ((cVarX1.X0() & iA) != 0) {
                                i5++;
                                cVar = cVar;
                                if (i5 == 1) {
                                    lVarH = cVarX1;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new x.c(new k.c[16], 0);
                                    }
                                    if (lVarH != 0) {
                                        cVar.b(lVarH);
                                        lVarH = 0;
                                    }
                                    cVar.b(cVarX1);
                                }
                            }
                            cVarX1 = cVarX1.T0();
                            lVarH = lVarH;
                            cVar = cVar;
                        }
                        if (i5 == 1) {
                        }
                    }
                    lVarH = d1.k.h(cVar);
                }
            }
            if (cVarM2 == cVarG2) {
                return;
            }
        }
    }

    public final void C2() {
        this.H = true;
        this.W.a();
        K2();
        if (y1.m.f(i1(), y1.m.f6131b.b())) {
            return;
        }
        e1().f1();
    }

    public final void D2() {
        if (k2(c1.a(1048576))) {
            int iA = c1.a(1048576);
            boolean zI = d1.i(iA);
            k.c cVarG2 = g2();
            if (!zI && (cVarG2 = cVarG2.Z0()) == null) {
                return;
            }
            for (k.c cVarM2 = m2(zI); cVarM2 != null && (cVarM2.S0() & iA) != 0; cVarM2 = cVarM2.T0()) {
                if ((cVarM2.X0() & iA) != 0) {
                    k.c cVarH = cVarM2;
                    x.c cVar = null;
                    while (cVarH != null) {
                        if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                            int i5 = 0;
                            for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                if ((cVarX1.X0() & iA) != 0) {
                                    i5++;
                                    if (i5 == 1) {
                                        cVarH = cVarX1;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new x.c(new k.c[16], 0);
                                        }
                                        if (cVarH != null) {
                                            cVar.b(cVarH);
                                            cVarH = null;
                                        }
                                        cVar.b(cVarX1);
                                    }
                                }
                            }
                            if (i5 == 1) {
                            }
                        }
                        cVarH = d1.k.h(cVar);
                    }
                }
                if (cVarM2 == cVarG2) {
                    return;
                }
            }
        }
    }

    public abstract void F2(p0.q0 q0Var, s0.c cVar);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l
    public void G0(long j5, float f5, s0.c cVar) {
        if (!this.D) {
            G2(j5, f5, null, cVar);
            return;
        }
        q0 q0VarB2 = b2();
        v3.n.b(q0VarB2);
        G2(q0VarB2.i1(), f5, null, cVar);
    }

    public final void H2(long j5, float f5, u3.l lVar, s0.c cVar) {
        G2(y1.m.k(j5, r0()), f5, lVar, cVar);
    }

    @Override // b1.i
    public long I(long j5) {
        return k0.b(e1()).r(h0(j5));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l
    public void I0(long j5, float f5, u3.l lVar) {
        if (!this.D) {
            G2(j5, f5, lVar, null);
            return;
        }
        q0 q0VarB2 = b2();
        v3.n.b(q0VarB2);
        G2(q0VarB2.i1(), f5, lVar, null);
    }

    public final void I2(o0.d dVar, boolean z4, boolean z5) {
        j1 j1Var = this.Y;
        if (j1Var != null) {
            if (this.I) {
                if (z5) {
                    long jC2 = c2();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jC2 >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jC2 & 4294967295L)) / 2.0f;
                    dVar.e(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (d0() >> 32)) + fIntBitsToFloat, ((int) (4294967295L & d0())) + fIntBitsToFloat2);
                } else if (z4) {
                    dVar.e(0.0f, 0.0f, (int) (d0() >> 32), (int) (4294967295L & d0()));
                }
                if (dVar.f()) {
                    return;
                }
            }
            j1Var.j(dVar, false);
        }
        float fG = y1.m.g(i1());
        dVar.i(dVar.b() + fG);
        dVar.j(dVar.c() + fG);
        float fH = y1.m.h(i1());
        dVar.k(dVar.d() + fH);
        dVar.h(dVar.a() + fH);
    }

    @Override // y1.k
    public float J() {
        return e1().Q().J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // b1.g
    public Object K() {
        if (!e1().r0().p(c1.a(64))) {
            return null;
        }
        g2();
        v3.z zVar = new v3.z();
        for (k.c cVarO = e1().r0().o(); cVarO != null; cVarO = cVarO.Z0()) {
            if ((c1.a(64) & cVarO.X0()) != 0) {
                int iA = c1.a(64);
                ?? cVar = 0;
                d1.l lVarH = cVarO;
                while (lVarH != 0) {
                    if (lVarH instanceof n1) {
                        zVar.f5627m = ((n1) lVarH).K(e1().Q(), zVar.f5627m);
                    } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                        k.c cVarX1 = lVarH.x1();
                        int i5 = 0;
                        lVarH = lVarH;
                        cVar = cVar;
                        while (cVarX1 != null) {
                            if ((cVarX1.X0() & iA) != 0) {
                                i5++;
                                cVar = cVar;
                                if (i5 == 1) {
                                    lVarH = cVarX1;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new x.c(new k.c[16], 0);
                                    }
                                    if (lVarH != 0) {
                                        cVar.b(lVarH);
                                        lVarH = 0;
                                    }
                                    cVar.b(cVarX1);
                                }
                            }
                            cVarX1 = cVarX1.T0();
                            lVarH = lVarH;
                            cVar = cVar;
                        }
                        if (i5 == 1) {
                        }
                    }
                    lVarH = d1.k.h(cVar);
                }
            }
        }
        return zVar.f5627m;
    }

    public final void K2() {
        if (this.Y != null) {
            if (this.Z != null) {
                this.Z = null;
            }
            X2(this, null, false, 2, null);
            g0.v1(e1(), false, 1, null);
        }
    }

    @Override // b1.i
    public final b1.i L() {
        if (!w()) {
            a1.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        w2();
        return e1().t0().G;
    }

    protected final long L1(long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) - A0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) - u0();
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        float fMax2 = Math.max(0.0f, fIntBitsToFloat2 / 2.0f);
        return o0.k.d((Float.floatToRawIntBits(fMax2) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    public final void L2(boolean z4) {
        this.D = z4;
    }

    @Override // b1.i
    public o0.g M(b1.i iVar, boolean z4) {
        if (!w()) {
            a1.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!iVar.w()) {
            a1.a.b("LayoutCoordinates " + iVar + " is not attached!");
        }
        a1 a1VarS2 = S2(iVar);
        a1VarS2.w2();
        a1 a1VarR1 = R1(a1VarS2);
        o0.d dVarE2 = e2();
        dVarE2.i(0.0f);
        dVarE2.k(0.0f);
        dVarE2.j((int) (iVar.d0() >> 32));
        dVarE2.h((int) (iVar.d0() & 4294967295L));
        a1 a1Var = a1VarS2;
        while (a1Var != a1VarR1) {
            boolean z5 = z4;
            J2(a1Var, dVarE2, z5, false, 4, null);
            if (dVarE2.f()) {
                return o0.g.f3821e.a();
            }
            a1Var = a1Var.G;
            v3.n.b(a1Var);
            z4 = z5;
        }
        J1(a1VarR1, dVarE2, z4);
        return o0.e.a(dVarE2);
    }

    protected final float M1(long j5, long j6) {
        if (A0() >= Float.intBitsToFloat((int) (j6 >> 32)) && u0() >= Float.intBitsToFloat((int) (j6 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jL1 = L1(j6);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jL1 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jL1 & 4294967295L));
        long jV2 = v2(j5);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jV2 >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jV2 & 4294967295L)) <= fIntBitsToFloat2) {
            return o0.f.j(jV2);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M2(b1.q r4) {
        /*
            r3 = this;
            b1.q r0 = r3.N
            if (r4 == r0) goto L8c
            r3.N = r4
            if (r0 == 0) goto L1c
            int r1 = r4.b()
            int r2 = r0.b()
            if (r1 != r2) goto L1c
            int r1 = r4.a()
            int r0 = r0.a()
            if (r1 == r0) goto L27
        L1c:
            int r0 = r4.b()
            int r1 = r4.a()
            r3.z2(r0, r1)
        L27:
            i.i0 r0 = r3.O
            if (r0 == 0) goto L34
            v3.n.b(r0)
            boolean r0 = r0.h()
            if (r0 != 0) goto L3e
        L34:
            java.util.Map r0 = r4.z()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8c
        L3e:
            i.i0 r0 = r3.O
            java.util.Map r1 = r4.z()
            boolean r0 = d1.b1.a(r0, r1)
            if (r0 != 0) goto L8c
            d1.b r0 = r3.V1()
            d1.a r0 = r0.z()
            r0.m()
            i.i0 r0 = r3.O
            if (r0 != 0) goto L5f
            i.i0 r0 = i.q0.b()
            r3.O = r0
        L5f:
            r0.j()
            java.util.Map r4 = r4.z()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L6e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L8c
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.u(r2, r1)
            goto L6e
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.a1.M2(b1.q):void");
    }

    public final void N1(p0.q0 q0Var, s0.c cVar) {
        j1 j1Var = this.Y;
        if (j1Var != null) {
            j1Var.d(q0Var, cVar);
            return;
        }
        float fG = y1.m.g(i1());
        float fH = y1.m.h(i1());
        q0Var.f(fG, fH);
        P1(q0Var, cVar);
        q0Var.f(-fG, -fH);
    }

    protected void N2(long j5) {
        this.P = j5;
    }

    protected final void O1(p0.q0 q0Var, p0.k1 k1Var) {
        q0Var.l(0.5f, 0.5f, ((int) (w0() >> 32)) - 0.5f, ((int) (w0() & 4294967295L)) - 0.5f, k1Var);
    }

    public final void O2(a1 a1Var) {
        this.F = a1Var;
    }

    public final void P2(a1 a1Var) {
        this.G = a1Var;
    }

    public abstract void Q1();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final boolean Q2() {
        k.c cVarM2 = m2(d1.i(c1.a(16)));
        if (cVarM2 != null && cVarM2.c1()) {
            int iA = c1.a(16);
            if (!cVarM2.X().c1()) {
                a1.a.b("visitLocalDescendants called on an unattached node");
            }
            k.c cVarX = cVarM2.X();
            if ((cVarX.S0() & iA) != 0) {
                while (cVarX != null) {
                    if ((cVarX.X0() & iA) != 0) {
                        d1.l lVarH = cVarX;
                        ?? cVar = 0;
                        while (lVarH != 0) {
                            if (lVarH instanceof q1) {
                                if (((q1) lVarH).s0()) {
                                    return true;
                                }
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar = cVar;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar = cVar;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar = cVar;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = d1.k.h(cVar);
                        }
                    }
                    cVarX = cVarX.T0();
                }
            }
        }
        return false;
    }

    public final a1 R1(a1 a1Var) {
        g0 g0VarE1 = a1Var.e1();
        g0 g0VarE12 = e1();
        if (g0VarE1 == g0VarE12) {
            k.c cVarG2 = a1Var.g2();
            k.c cVarG22 = g2();
            int iA = c1.a(2);
            if (!cVarG22.X().c1()) {
                a1.a.b("visitLocalAncestors called on an unattached node");
            }
            for (k.c cVarZ0 = cVarG22.X().Z0(); cVarZ0 != null; cVarZ0 = cVarZ0.Z0()) {
                if ((cVarZ0.X0() & iA) != 0 && cVarZ0 == cVarG2) {
                    return a1Var;
                }
            }
            return this;
        }
        while (g0VarE1.R() > g0VarE12.R()) {
            g0VarE1 = g0VarE1.x0();
            v3.n.b(g0VarE1);
        }
        while (g0VarE12.R() > g0VarE1.R()) {
            g0VarE12 = g0VarE12.x0();
            v3.n.b(g0VarE12);
        }
        while (g0VarE1 != g0VarE12) {
            g0VarE1 = g0VarE1.x0();
            g0VarE12 = g0VarE12.x0();
            if (g0VarE1 == null || g0VarE12 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (g0VarE12 != e1()) {
            if (g0VarE1 != a1Var.e1()) {
                return g0VarE1.X();
            }
            return a1Var;
        }
        return this;
    }

    public long S1(long j5, boolean z4) {
        if (z4 || !m1()) {
            j5 = y1.n.b(j5, i1());
        }
        j1 j1Var = this.Y;
        return j1Var != null ? j1Var.b(j5, true) : j5;
    }

    @Override // d1.l1
    public boolean T() {
        return (this.Y == null || this.H || !e1().w()) ? false : true;
    }

    public long T2(long j5, boolean z4) {
        j1 j1Var = this.Y;
        if (j1Var != null) {
            j5 = j1Var.b(j5, false);
        }
        return (z4 || !m1()) ? y1.n.c(j5, i1()) : j5;
    }

    @Override // b1.i
    public long U(b1.i iVar, long j5, boolean z4) {
        if (iVar instanceof b1.m) {
            b1.m mVar = (b1.m) iVar;
            mVar.a().w2();
            return o0.f.e(mVar.U(this, o0.f.e(j5 ^ (-9223372034707292160L)), z4) ^ (-9223372034707292160L));
        }
        a1 a1VarS2 = S2(iVar);
        a1VarS2.w2();
        a1 a1VarR1 = R1(a1VarS2);
        while (a1VarS2 != a1VarR1) {
            j5 = a1VarS2.T2(j5, z4);
            a1VarS2 = a1VarS2.G;
            v3.n.b(a1VarS2);
        }
        return K1(a1VarR1, j5, z4);
    }

    public d1.b V1() {
        return e1().c0().b();
    }

    public final o0.g V2() {
        if (!w()) {
            return o0.g.f3821e.a();
        }
        b1.i iVarD = b1.j.d(this);
        o0.d dVarE2 = e2();
        long jL1 = L1(c2());
        int i5 = (int) (jL1 >> 32);
        dVarE2.i(-Float.intBitsToFloat(i5));
        int i6 = (int) (jL1 & 4294967295L);
        dVarE2.k(-Float.intBitsToFloat(i6));
        dVarE2.j(A0() + Float.intBitsToFloat(i5));
        dVarE2.h(u0() + Float.intBitsToFloat(i6));
        a1 a1Var = this;
        while (a1Var != iVarD) {
            a1Var.I2(dVarE2, false, true);
            if (dVarE2.f()) {
                return o0.g.f3821e.a();
            }
            a1Var = a1Var.G;
            v3.n.b(a1Var);
        }
        return o0.e.a(dVarE2);
    }

    public final void W2(u3.l lVar, boolean z4) {
        k1 k1VarW0;
        if (!(lVar == null || this.Z == null)) {
            a1.a.a("layerBlock can't be provided when explicitLayer is provided");
        }
        g0 g0VarE1 = e1();
        boolean z5 = (!z4 && this.J == lVar && v3.n.a(this.K, g0VarE1.Q()) && this.L == g0VarE1.getLayoutDirection()) ? false : true;
        this.K = g0VarE1.Q();
        this.L = g0VarE1.getLayoutDirection();
        if (!g0VarE1.w() || lVar == null) {
            this.J = null;
            j1 j1Var = this.Y;
            if (j1Var != null) {
                if (!p0.h1.a(j1Var.h())) {
                    g0VarE1.f1();
                }
                j1Var.e();
                g0VarE1.E1(true);
                this.W.a();
                if (w() && g0VarE1.v() && (k1VarW0 = g0VarE1.w0()) != null) {
                    k1VarW0.w(g0VarE1);
                }
            }
            this.Y = null;
            this.X = false;
            return;
        }
        this.J = lVar;
        if (this.Y != null) {
            if (z5 && Z2(this, false, 1, null)) {
                g0VarE1.f1();
                k0.b(g0VarE1).getRectManager().k(g0VarE1);
                return;
            }
            return;
        }
        j1 j1VarJ = k1.j(k0.b(g0VarE1), W1(), this.W, null, 4, null);
        j1VarJ.c(w0());
        j1VarJ.f(i1());
        this.Y = j1VarJ;
        Z2(this, false, 1, null);
        g0VarE1.E1(true);
        this.W.a();
    }

    public final boolean X1() {
        return this.E;
    }

    public final boolean Y1() {
        return this.X;
    }

    public final long Z1() {
        return B0();
    }

    public final j1 a2() {
        return this.Y;
    }

    protected final boolean a3(long j5) {
        if ((((9187343241974906880L ^ (j5 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        j1 j1Var = this.Y;
        return j1Var == null || !this.I || j1Var.i(j5);
    }

    public abstract q0 b2();

    @Override // d1.p0
    public p0 c1() {
        return this.F;
    }

    public final long c2() {
        return this.K.t0(e1().B0().a());
    }

    @Override // b1.i
    public long d(long j5) {
        if (!w()) {
            a1.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return k0.b(e1()).d(h0(j5));
    }

    @Override // b1.i
    public final long d0() {
        return w0();
    }

    @Override // d1.p0
    public boolean d1() {
        return this.N != null;
    }

    public final b1.i d2() {
        if (!w()) {
            a1.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        w2();
        return this.G;
    }

    @Override // d1.p0
    public g0 e1() {
        return this.C;
    }

    protected final o0.d e2() {
        o0.d dVar = this.R;
        if (dVar != null) {
            return dVar;
        }
        o0.d dVar2 = new o0.d(0.0f, 0.0f, 0.0f, 0.0f);
        this.R = dVar2;
        return dVar2;
    }

    @Override // d1.p0
    public b1.q f1() {
        b1.q qVar = this.N;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // d1.p0
    public p0 g1() {
        return this.G;
    }

    public abstract k.c g2();

    @Override // y1.d
    public float getDensity() {
        return e1().Q().getDensity();
    }

    @Override // b1.h
    public y1.s getLayoutDirection() {
        return e1().getLayoutDirection();
    }

    @Override // b1.i
    public long h0(long j5) {
        if (!w()) {
            a1.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        w2();
        long jU2 = j5;
        for (a1 a1Var = this; a1Var != null; a1Var = a1Var.G) {
            jU2 = U2(a1Var, jU2, false, 2, null);
        }
        return jU2;
    }

    public final a1 h2() {
        return this.F;
    }

    @Override // d1.p0
    public long i1() {
        return this.P;
    }

    public final a1 i2() {
        return this.G;
    }

    public final float j2() {
        return this.Q;
    }

    @Override // b1.i
    public long k0(b1.i iVar, long j5) {
        return U(iVar, j5, true);
    }

    public final k.c l2(int i5) {
        boolean zI = d1.i(i5);
        k.c cVarG2 = g2();
        if (!zI && (cVarG2 = cVarG2.Z0()) == null) {
            return null;
        }
        for (k.c cVarM2 = m2(zI); cVarM2 != null && (cVarM2.S0() & i5) != 0; cVarM2 = cVarM2.T0()) {
            if ((cVarM2.X0() & i5) != 0) {
                return cVarM2;
            }
            if (cVarM2 == cVarG2) {
                return null;
            }
        }
        return null;
    }

    public final void p2(f fVar, long j5, u uVar, int i5, boolean z4) {
        boolean z5;
        k.c cVarL2 = l2(fVar.a());
        boolean z6 = false;
        if (!a3(j5)) {
            if (x0.f0.g(i5, x0.f0.f5905a.d())) {
                float fM1 = M1(j5, c2());
                if ((Float.floatToRawIntBits(fM1) & Integer.MAX_VALUE) >= 2139095040 || !uVar.r(fM1, false)) {
                    return;
                }
                o2(cVarL2, fVar, j5, uVar, i5, false, fM1);
                return;
            }
            return;
        }
        if (cVarL2 == null) {
            q2(fVar, j5, uVar, i5, z4);
            return;
        }
        if (t2(j5)) {
            n2(cVarL2, fVar, j5, uVar, i5, z4);
            return;
        }
        float fM12 = !x0.f0.g(i5, x0.f0.f5905a.d()) ? Float.POSITIVE_INFINITY : M1(j5, c2());
        if ((Float.floatToRawIntBits(fM12) & Integer.MAX_VALUE) < 2139095040) {
            z5 = z4;
            if (uVar.r(fM12, z5)) {
                z6 = true;
            }
        } else {
            z5 = z4;
        }
        E2(cVarL2, fVar, j5, uVar, i5, z5, fM12, z6);
    }

    public void q2(f fVar, long j5, u uVar, int i5, boolean z4) {
        a1 a1Var = this.F;
        if (a1Var != null) {
            a1Var.p2(fVar, T1(a1Var, j5, false, 2, null), uVar, i5, z4);
        }
    }

    @Override // d1.p0
    public void r1() {
        s0.c cVar = this.Z;
        if (cVar != null) {
            G0(i1(), this.Q, cVar);
        } else {
            I0(i1(), this.Q, this.J);
        }
    }

    public void r2() {
        j1 j1Var = this.Y;
        if (j1Var != null) {
            j1Var.invalidate();
            return;
        }
        a1 a1Var = this.G;
        if (a1Var != null) {
            a1Var.r2();
        }
    }

    protected final boolean t2(long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        return fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < ((float) A0()) && fIntBitsToFloat2 < ((float) u0());
    }

    public final boolean u2() {
        if (this.Y != null && this.M <= 0.0f) {
            return true;
        }
        a1 a1Var = this.G;
        if (a1Var != null) {
            return a1Var.u2();
        }
        return false;
    }

    @Override // b1.i
    public boolean w() {
        return g2().c1();
    }

    public final void w2() {
        e1().c0().H();
    }

    public void x2() {
        j1 j1Var = this.Y;
        if (j1Var != null) {
            j1Var.invalidate();
        }
    }

    public final void y2() {
        K2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [x.c] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [x.c] */
    protected void z2(int i5, int i6) {
        a1 a1Var;
        j1 j1Var = this.Y;
        if (j1Var != null) {
            j1Var.c(y1.q.c((i5 << 32) | (i6 & 4294967295L)));
        } else if (e1().v() && (a1Var = this.G) != null) {
            a1Var.r2();
        }
        L0(y1.q.c((i6 & 4294967295L) | (i5 << 32)));
        if (this.J != null) {
            Y2(false);
        }
        int iA = c1.a(4);
        boolean zI = d1.i(iA);
        k.c cVarG2 = g2();
        if (zI || (cVarG2 = cVarG2.Z0()) != null) {
            for (k.c cVarM2 = m2(zI); cVarM2 != null && (cVarM2.S0() & iA) != 0; cVarM2 = cVarM2.T0()) {
                if ((cVarM2.X0() & iA) != 0) {
                    d1.l lVarH = cVarM2;
                    ?? cVar = 0;
                    while (lVarH != 0) {
                        if (lVarH instanceof r) {
                            ((r) lVarH).G0();
                        } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                            k.c cVarX1 = lVarH.x1();
                            int i7 = 0;
                            lVarH = lVarH;
                            cVar = cVar;
                            while (cVarX1 != null) {
                                if ((cVarX1.X0() & iA) != 0) {
                                    i7++;
                                    cVar = cVar;
                                    if (i7 == 1) {
                                        lVarH = cVarX1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new x.c(new k.c[16], 0);
                                        }
                                        if (lVarH != 0) {
                                            cVar.b(lVarH);
                                            lVarH = 0;
                                        }
                                        cVar.b(cVarX1);
                                    }
                                }
                                cVarX1 = cVarX1.T0();
                                lVarH = lVarH;
                                cVar = cVar;
                            }
                            if (i7 == 1) {
                            }
                        }
                        lVarH = d1.k.h(cVar);
                    }
                }
                if (cVarM2 == cVarG2) {
                    break;
                }
            }
        }
        k1 k1VarW0 = e1().w0();
        if (k1VarW0 != null) {
            k1VarW0.w(e1());
        }
    }

    @Override // d1.p0
    public b1.i s() {
        return this;
    }
}
