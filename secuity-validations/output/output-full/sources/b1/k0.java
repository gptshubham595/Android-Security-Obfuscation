package b1;

import c1.h2;
import java.util.List;
import v.o2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k0 implements v.i, s1, i {
    public static final d0 P = new d0();
    public static final c0 Q = new c0();
    public static final a0 R = new a0(0);
    public h2 A;
    public v.a0 B;
    public g0 C;
    public g0 D;
    public boolean E;
    public final g1 F;
    public final n0 G;
    public z0.v H;
    public k1 I;
    public boolean J;
    public h0.m K;
    public h0.m L;
    public boolean M;
    public int N;
    public boolean O;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f405d;

    /* renamed from: e, reason: collision with root package name */
    public int f406e;

    /* renamed from: f, reason: collision with root package name */
    public long f407f;

    /* renamed from: g, reason: collision with root package name */
    public long f408g;

    /* renamed from: h, reason: collision with root package name */
    public long f409h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f410i;

    /* renamed from: j, reason: collision with root package name */
    public k0 f411j;

    /* renamed from: k, reason: collision with root package name */
    public int f412k;

    /* renamed from: l, reason: collision with root package name */
    public final d1 f413l;

    /* renamed from: m, reason: collision with root package name */
    public x.e f414m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f415n;

    /* renamed from: o, reason: collision with root package name */
    public k0 f416o;

    /* renamed from: p, reason: collision with root package name */
    public r1 f417p;

    /* renamed from: q, reason: collision with root package name */
    public int f418q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f419r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f420s;

    /* renamed from: t, reason: collision with root package name */
    public i1.i f421t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f422u;

    /* renamed from: v, reason: collision with root package name */
    public final x.e f423v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f424w;

    /* renamed from: x, reason: collision with root package name */
    public z0.z f425x;

    /* renamed from: y, reason: collision with root package name */
    public w1.c f426y;

    /* renamed from: z, reason: collision with root package name */
    public w1.i f427z;

    public k0(int i4) {
        this(i1.j.f1669a.addAndGet(1), (i4 & 1) == 0);
    }

    public static boolean M(k0 k0Var) {
        a1 a1Var = k0Var.G.f469p;
        w1.a aVar = a1Var.f313m ? new w1.a(a1Var.f3856g) : null;
        if (aVar == null) {
            k0Var.getClass();
            return false;
        }
        if (k0Var.C == g0.f374f) {
            k0Var.e();
        }
        return k0Var.G.f469p.Y(aVar.f3628a);
    }

    public static void Q(k0 k0Var, boolean z4, int i4) {
        k0 k0VarR;
        if ((i4 & 1) != 0) {
            z4 = false;
        }
        boolean z5 = (i4 & 4) != 0;
        if (k0Var.f411j == null) {
            y0.a.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        r1 r1Var = k0Var.f417p;
        if (r1Var == null || k0Var.f419r || k0Var.f405d) {
            return;
        }
        ((c1.w) r1Var).w(k0Var, true, z4);
        if (z5) {
            w0 w0Var = k0Var.G.f470q;
            p3.g.b(w0Var);
            n0 n0Var = w0Var.f543i;
            k0 k0VarR2 = n0Var.f454a.r();
            g0 g0Var = n0Var.f454a.C;
            if (k0VarR2 == null || g0Var == g0.f374f) {
                return;
            }
            while (k0VarR2.C == g0Var && (k0VarR = k0VarR2.r()) != null) {
                k0VarR2 = k0VarR;
            }
            int iOrdinal = g0Var.ordinal();
            if (iOrdinal == 0) {
                if (k0VarR2.f411j != null) {
                    Q(k0VarR2, z4, 6);
                    return;
                } else {
                    S(k0VarR2, z4, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (k0VarR2.f411j != null) {
                k0VarR2.P(z4);
            } else {
                k0VarR2.R(z4);
            }
        }
    }

    public static void S(k0 k0Var, boolean z4, int i4) {
        r1 r1Var;
        k0 k0VarR;
        if ((i4 & 1) != 0) {
            z4 = false;
        }
        boolean z5 = (i4 & 4) != 0;
        if (k0Var.f419r || k0Var.f405d || (r1Var = k0Var.f417p) == null) {
            return;
        }
        ((c1.w) r1Var).w(k0Var, false, z4);
        if (z5) {
            n0 n0Var = k0Var.G.f469p.f309i;
            k0 k0VarR2 = n0Var.f454a.r();
            g0 g0Var = n0Var.f454a.C;
            if (k0VarR2 == null || g0Var == g0.f374f) {
                return;
            }
            while (k0VarR2.C == g0Var && (k0VarR = k0VarR2.r()) != null) {
                k0VarR2 = k0VarR;
            }
            int iOrdinal = g0Var.ordinal();
            if (iOrdinal == 0) {
                S(k0VarR2, z4, 6);
            } else {
                if (iOrdinal != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                k0VarR2.R(z4);
            }
        }
    }

    public static void T(k0 k0Var) {
        n0 n0Var = k0Var.G;
        if (h0.f392a[n0Var.f457d.ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + n0Var.f457d);
        }
        if (n0Var.f458e) {
            Q(k0Var, true, 6);
            return;
        }
        if (n0Var.f459f) {
            k0Var.P(true);
        }
        if (k0Var.o()) {
            S(k0Var, true, 6);
        } else if (k0Var.n()) {
            k0Var.R(true);
        }
    }

    private final String j(k0 k0Var) {
        StringBuilder sb = new StringBuilder("Cannot insert ");
        sb.append(k0Var);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(g(0));
        sb.append(" Other tree: ");
        k0 k0Var2 = k0Var.f416o;
        sb.append(k0Var2 != null ? k0Var2.g(0) : null);
        return sb.toString();
    }

    public final void A() {
        g1 g1Var = this.F;
        k1 k1Var = g1Var.f379d;
        s sVar = g1Var.f378c;
        while (k1Var != sVar) {
            p3.g.c(k1Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            z zVar = (z) k1Var;
            q1 q1Var = zVar.K;
            if (q1Var != null) {
                q1Var.invalidate();
            }
            k1Var = zVar.f429r;
        }
        q1 q1Var2 = g1Var.f378c.K;
        if (q1Var2 != null) {
            q1Var2.invalidate();
        }
    }

    public final void B() {
        if (this.f405d) {
            k0 k0VarR = r();
            if (k0VarR != null) {
                k0VarR.B();
                return;
            }
            return;
        }
        if (this.f411j != null) {
            Q(this, false, 7);
        } else {
            S(this, false, 7);
        }
    }

    public final void C() {
        if (o1.b.j(this.f407f, 9223372034707292159L)) {
            return;
        }
        this.f407f = 9223372034707292159L;
        x.e eVarV = v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((k0) objArr[i5]).C();
        }
    }

    public final void D() {
        if (this.f422u) {
            return;
        }
        if (this.F.f377b.f1359i != null || this.L != null) {
            this.f420s = true;
            return;
        }
        i1.i iVar = this.f421t;
        this.f422u = true;
        p3.n nVar = new p3.n();
        nVar.f2530d = new i1.i();
        t1 snapshotObserver = ((c1.w) l.r(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.f522d, new j0(0, this, nVar));
        this.f422u = false;
        this.f421t = (i1.i) nVar.f2530d;
        this.f420s = false;
        c1.w wVar = (c1.w) l.r(this);
        wVar.getSemanticsOwner().b(this, iVar);
        wVar.y();
    }

    public final void E() {
        k0 k0Var;
        if (this.f412k > 0) {
            this.f415n = true;
        }
        if (!this.f405d || (k0Var = this.f416o) == null) {
            return;
        }
        k0Var.E();
    }

    public final boolean F() {
        return this.f417p != null;
    }

    public final boolean G() {
        return this.G.f469p.f318r;
    }

    public final Boolean H() {
        w0 w0Var = this.G.f470q;
        if (w0Var != null) {
            return Boolean.valueOf(w0Var.j());
        }
        return null;
    }

    public final void I(int i4, int i5, int i6) {
        if (i4 == i5) {
            return;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i4 > i5 ? i4 + i7 : i4;
            int i9 = i4 > i5 ? i5 + i7 : (i5 + i6) - 2;
            d1 d1Var = this.f413l;
            x.e eVar = (x.e) d1Var.f334e;
            i0 i0Var = (i0) d1Var.f335f;
            Object objK = eVar.k(i8);
            i0Var.a();
            ((x.e) d1Var.f334e).a(i9, (k0) objK);
            i0Var.a();
        }
        L();
        E();
        B();
    }

    public final void J(k0 k0Var) {
        if (k0Var.G.f465l > 0) {
            this.G.d(r0.f465l - 1);
        }
        if (this.f417p != null) {
            k0Var.h();
        }
        k0Var.f416o = null;
        if (k0Var.N > 0) {
            X(this.N - 1);
        }
        k0Var.F.f379d.f430s = null;
        if (k0Var.f405d) {
            this.f412k--;
            x.e eVar = (x.e) k0Var.f413l.f334e;
            Object[] objArr = eVar.f3741d;
            int i4 = eVar.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                ((k0) objArr[i5]).F.f379d.f430s = null;
            }
        }
        E();
        L();
    }

    public final void K() {
        this.f410i = true;
        x.e eVarV = v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((k0) objArr[i5]).C();
        }
    }

    public final void L() {
        if (!this.f405d) {
            this.f424w = true;
            return;
        }
        k0 k0VarR = r();
        if (k0VarR != null) {
            k0VarR.L();
        }
    }

    public final void N() {
        d1 d1Var = this.f413l;
        x.e eVar = (x.e) d1Var.f334e;
        x.e eVar2 = (x.e) d1Var.f334e;
        int i4 = eVar.f3743f;
        while (true) {
            i4--;
            if (-1 >= i4) {
                eVar2.g();
                ((i0) d1Var.f335f).a();
                return;
            }
            J((k0) eVar2.f3741d[i4]);
        }
    }

    public final void O(int i4, int i5) {
        if (i5 < 0) {
            y0.a.a("count (" + i5 + ") must be greater than 0");
        }
        int i6 = (i5 + i4) - 1;
        if (i4 > i6) {
            return;
        }
        while (true) {
            d1 d1Var = this.f413l;
            J((k0) ((x.e) d1Var.f334e).f3741d[i6]);
            Object objK = ((x.e) d1Var.f334e).k(i6);
            ((i0) d1Var.f335f).a();
            if (i6 == i4) {
                return;
            } else {
                i6--;
            }
        }
    }

    public final void P(boolean z4) {
        r1 r1Var;
        if (this.f405d || (r1Var = this.f417p) == null) {
            return;
        }
        ((c1.w) r1Var).x(this, true, z4);
    }

    public final void R(boolean z4) {
        r1 r1Var;
        if (this.f405d || (r1Var = this.f417p) == null) {
            return;
        }
        ((c1.w) r1Var).x(this, false, z4);
    }

    public final void U() {
        x.e eVarV = v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var = (k0) objArr[i5];
            g0 g0Var = k0Var.D;
            k0Var.C = g0Var;
            if (g0Var != g0.f374f) {
                k0Var.U();
            }
        }
    }

    public final void V(Throwable th) throws Throwable {
        v.a0 a0Var = this.B;
        o2 o2Var = g0.d.f1308a;
        d0.j jVar = (d0.j) a0Var;
        jVar.getClass();
        g0.c cVar = (g0.c) v.y.l(jVar, o2Var);
        if (cVar == null) {
            throw th;
        }
        a.a.K(th, new g0.b(0, cVar, this));
        throw th;
    }

    public final void W(w1.c cVar) {
        if (p3.g.a(this.f426y, cVar)) {
            return;
        }
        this.f426y = cVar;
        B();
        k0 k0VarR = r();
        if (k0VarR != null) {
            k0VarR.z();
        }
        A();
        for (h0.l lVar = this.F.f381f; lVar != null; lVar = lVar.f1359i) {
            lVar.c();
        }
    }

    public final void X(int i4) {
        k0 k0VarR;
        k0 k0VarR2;
        int i5 = this.N;
        if (i5 != i4) {
            if (i4 > 0 && i5 == 0 && (k0VarR2 = r()) != null) {
                k0VarR2.X(k0VarR2.N + 1);
            }
            if (i4 == 0 && this.N > 0 && (k0VarR = r()) != null) {
                k0VarR.X(k0VarR.N - 1);
            }
            this.N = i4;
        }
    }

    public final void Y(k0 k0Var) {
        if (p3.g.a(k0Var, this.f411j)) {
            return;
        }
        this.f411j = k0Var;
        n0 n0Var = this.G;
        if (k0Var != null) {
            if (n0Var.f470q == null) {
                n0Var.f470q = new w0(n0Var);
            }
            g1 g1Var = this.F;
            k1 k1Var = g1Var.f378c.f429r;
            for (k1 k1Var2 = g1Var.f379d; !p3.g.a(k1Var2, k1Var) && k1Var2 != null; k1Var2 = k1Var2.f429r) {
                k1Var2.n0();
            }
        } else {
            n0Var.f470q = null;
            n0Var.f459f = false;
            n0Var.f458e = false;
        }
        B();
    }

    public final void Z(h0.m mVar) {
        if (this.f405d && this.K != h0.j.f1353a) {
            y0.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.O) {
            y0.a.a("modifier is updated when deactivated");
        }
        if (!F()) {
            this.L = mVar;
            return;
        }
        c(mVar);
        if (this.f420s) {
            D();
        }
    }

    @Override // v.i
    public final void a() {
        i0.c cVar;
        z0.v vVar = this.H;
        if (vVar != null) {
            vVar.e(true);
        }
        this.O = true;
        h0.l lVar = this.F.f380e;
        for (h0.l lVar2 = lVar; lVar2 != null; lVar2 = lVar2.f1358h) {
            if (lVar2.f1367q) {
                lVar2.U();
            }
        }
        for (h0.l lVar3 = lVar; lVar3 != null; lVar3 = lVar3.f1358h) {
            if (lVar3.f1367q) {
                lVar3.W();
            }
        }
        while (lVar != null) {
            if (lVar.f1367q) {
                lVar.Q();
            }
            lVar = lVar.f1358h;
        }
        if (F()) {
            this.f421t = null;
            this.f420s = false;
        }
        r1 r1Var = this.f417p;
        if (r1Var != null) {
            c1.w wVar = (c1.w) r1Var;
            wVar.getRectManager().j(this);
            if (c1.w.g() && (cVar = wVar.H) != null && cVar.f1620g.e(this.f406e)) {
                cVar.f1614a.i(cVar.f1616c, this.f406e, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void a0(h2 h2Var) {
        if (p3.g.a(this.A, h2Var)) {
            return;
        }
        this.A = h2Var;
        h0.l lVar = this.F.f381f;
        if ((lVar.f1357g & 16) != 0) {
            while (lVar != null) {
                if ((lVar.f1356f & 16) != 0) {
                    ?? E = lVar;
                    ?? eVar = 0;
                    while (E != 0) {
                        if (E instanceof v1) {
                            ((v1) E).m();
                        } else if ((E.f1356f & 16) != 0 && (E instanceof k)) {
                            int i4 = 0;
                            h0.l lVar2 = null;
                            E = E;
                            eVar = eVar;
                            while (lVar2 != null) {
                                if ((lVar2.f1356f & 16) != 0) {
                                    i4++;
                                    eVar = eVar;
                                    if (i4 == 1) {
                                        E = lVar2;
                                    } else {
                                        if (eVar == 0) {
                                            eVar = new x.e(new h0.l[16]);
                                        }
                                        if (E != 0) {
                                            eVar.b(E);
                                            E = 0;
                                        }
                                        eVar.b(lVar2);
                                    }
                                }
                                lVar2 = lVar2.f1359i;
                                E = E;
                                eVar = eVar;
                            }
                            if (i4 == 1) {
                            }
                        }
                        E = l.e(eVar);
                    }
                }
                if ((lVar.f1357g & 16) == 0) {
                    return;
                } else {
                    lVar = lVar.f1359i;
                }
            }
        }
    }

    @Override // v.i
    public final void b() {
        z0.v vVar = this.H;
        if (vVar != null) {
            vVar.b();
        }
        g1 g1Var = this.F;
        k1 k1Var = g1Var.f378c.f429r;
        for (k1 k1Var2 = g1Var.f379d; !p3.g.a(k1Var2, k1Var) && k1Var2 != null; k1Var2 = k1Var2.f429r) {
            k1Var2.G0();
        }
    }

    public final void b0() {
        if (this.f412k <= 0 || !this.f415n) {
            return;
        }
        this.f415n = false;
        x.e eVar = this.f414m;
        if (eVar == null) {
            eVar = new x.e(new k0[16]);
            this.f414m = eVar;
        }
        eVar.g();
        x.e eVar2 = (x.e) this.f413l.f334e;
        Object[] objArr = eVar2.f3741d;
        int i4 = eVar2.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var = (k0) objArr[i5];
            if (k0Var.f405d) {
                eVar.d(eVar.f3743f, k0Var.v());
            } else {
                eVar.b(k0Var);
            }
        }
        n0 n0Var = this.G;
        n0Var.f469p.f325y = true;
        w0 w0Var = n0Var.f470q;
        if (w0Var != null) {
            w0Var.f556v = true;
        }
    }

    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v3, types: [b1.k1, h0.l] */
    public final void c(h0.m mVar) {
        ?? r7;
        g1 g1Var;
        f1 f1Var;
        x.e eVar;
        boolean z4;
        boolean z5;
        z zVar;
        boolean z6;
        x.e eVar2;
        boolean z7;
        a aVar;
        g1 g1Var2 = this.F;
        boolean zD = g1Var2.d(16);
        h0.l lVar = g1Var2.f380e;
        boolean zD2 = g1Var2.d(1024);
        this.K = mVar;
        s sVar = g1Var2.f378c;
        k0 k0Var = g1Var2.f376a;
        h0.l lVar2 = g1Var2.f381f;
        f1 f1Var2 = g1Var2.f377b;
        if (lVar2 == f1Var2) {
            y0.a.b("padChain called on already padded chain");
        }
        h0.l lVar3 = g1Var2.f381f;
        lVar3.f1358h = f1Var2;
        f1Var2.f1359i = lVar3;
        x.e eVar3 = g1Var2.f382g;
        int i4 = eVar3 != null ? eVar3.f3743f : 0;
        x.e eVar4 = g1Var2.f383h;
        if (eVar4 == null) {
            eVar4 = new x.e(new h0.k[16]);
        }
        x.e eVar5 = g1Var2.f384i;
        eVar5.b(mVar);
        a aVar2 = null;
        while (true) {
            int i5 = eVar5.f3743f;
            if (i5 == 0) {
                break;
            }
            h0.m mVar2 = (h0.m) eVar5.k(i5 - 1);
            if (mVar2 instanceof h0.g) {
                h0.g gVar = (h0.g) mVar2;
                eVar5.b(gVar.f1350b);
                eVar5.b(gVar.f1349a);
            } else if (mVar2 instanceof h0.k) {
                eVar4.b(mVar2);
            } else {
                if (aVar2 == null) {
                    aVar = new a(1, eVar4);
                    aVar2 = aVar;
                } else {
                    aVar = aVar2;
                }
                mVar2.a(aVar);
            }
        }
        int i6 = eVar4.f3743f;
        if (i6 == i4) {
            h0.l lVar4 = f1Var2.f1359i;
            int i7 = 0;
            while (lVar4 != null && i7 < i4) {
                if (eVar3 == null) {
                    throw c.d("expected prior modifier list to be non-empty");
                }
                h0.k kVar = (h0.k) eVar3.f3741d[i7];
                h0.k kVar2 = (h0.k) eVar4.f3741d[i7];
                if (p3.g.a(kVar, kVar2)) {
                    eVar2 = eVar3;
                    z7 = 2;
                } else {
                    eVar2 = eVar3;
                    z7 = kVar.getClass() == kVar2.getClass();
                }
                if (!z7) {
                    lVar4 = lVar4.f1358h;
                    break;
                }
                if (z7) {
                    g1.g(kVar, kVar2, lVar4);
                }
                lVar4 = lVar4.f1359i;
                i7++;
                eVar3 = eVar2;
            }
            eVar2 = eVar3;
            if (i7 >= i4) {
                g1Var2 = g1Var2;
                eVar3 = eVar2;
                z5 = false;
                g1Var = g1Var2;
                f1Var = f1Var2;
                eVar = eVar4;
                z4 = false;
                r7 = z5;
            } else {
                if (eVar2 == null) {
                    throw c.d("expected prior modifier list to be non-empty");
                }
                if (lVar4 == null) {
                    throw c.d("structuralUpdate requires a non-null tail");
                }
                boolean z8 = k0Var.L != null;
                h0.l lVar5 = lVar4;
                g1Var = g1Var2;
                eVar = eVar4;
                eVar3 = eVar2;
                z6 = false;
                g1Var.f(i7, eVar3, eVar, lVar5, !z8);
                f1Var = f1Var2;
                z4 = true;
                r7 = z6;
            }
        } else {
            r7 = 0;
            z6 = false;
            z5 = false;
            h0.m mVar3 = k0Var.L;
            if (mVar3 != null && i4 == 0) {
                h0.l lVarB = f1Var2;
                for (int i8 = 0; i8 < eVar4.f3743f; i8++) {
                    lVarB = g1.b((h0.k) eVar4.f3741d[i8], lVarB);
                }
                int i9 = 0;
                for (h0.l lVar6 = lVar.f1358h; lVar6 != null && lVar6 != f1Var2; lVar6 = lVar6.f1358h) {
                    i9 |= lVar6.f1356f;
                    lVar6.f1357g = i9;
                }
                g1Var = g1Var2;
                f1Var = f1Var2;
                eVar = eVar4;
                z4 = true;
                r7 = z6;
            } else if (i6 != 0) {
                if (eVar3 == null) {
                    eVar3 = new x.e(new h0.k[16]);
                }
                g1Var = g1Var2;
                f1Var = f1Var2;
                eVar = eVar4;
                g1Var.f(0, eVar3, eVar, f1Var, !(mVar3 != null));
                z4 = true;
            } else {
                if (eVar3 == null) {
                    throw c.d("expected prior modifier list to be non-empty");
                }
                h0.l lVar7 = f1Var2.f1359i;
                for (int i10 = 0; lVar7 != null && i10 < eVar3.f3743f; i10++) {
                    lVar7 = g1.c(lVar7).f1359i;
                }
                k0 k0VarR = k0Var.r();
                sVar.f430s = k0VarR != null ? k0VarR.F.f378c : null;
                g1Var2.f379d = sVar;
                g1Var = g1Var2;
                f1Var = f1Var2;
                eVar = eVar4;
                z4 = false;
                r7 = z5;
            }
        }
        g1Var.f382g = eVar;
        if (eVar3 != null) {
            eVar3.g();
        } else {
            eVar3 = r7;
        }
        g1Var.f383h = eVar3;
        h0.l lVar8 = f1Var.f1359i;
        if (lVar8 != null) {
            lVar = lVar8;
        }
        lVar.f1358h = r7;
        f1Var.f1359i = r7;
        f1Var.f1357g = -1;
        f1Var.f1361k = r7;
        if (lVar == f1Var) {
            y0.a.b("trimChain did not update the head");
        }
        g1Var.f381f = lVar;
        if (z4) {
            k0 k0Var2 = g1Var.f376a;
            k1 k1Var = g1Var.f378c;
            for (h0.l lVar9 = g1Var.f380e.f1358h; lVar9 != null; lVar9 = lVar9.f1358h) {
                x xVarF = l.f(lVar9);
                if (xVarF != null) {
                    k1 k1Var2 = lVar9.f1361k;
                    if (k1Var2 != null) {
                        z zVar2 = (z) k1Var2;
                        x xVar = zVar2.P;
                        zVar2.S0(xVarF);
                        zVar = zVar2;
                        if (xVar != lVar9) {
                            q1 q1Var = zVar2.K;
                            zVar = zVar2;
                            if (q1Var != null) {
                                ((c1.w1) q1Var).invalidate();
                                zVar = zVar2;
                            }
                        }
                    } else {
                        z zVar3 = new z(k0Var2, xVarF);
                        lVar9.X(zVar3);
                        zVar = zVar3;
                    }
                    k1Var.f430s = zVar;
                    zVar.f429r = k1Var;
                    k1Var = zVar;
                } else {
                    lVar9.X(k1Var);
                }
            }
            k0 k0VarR2 = k0Var2.r();
            k1Var.f430s = k0VarR2 != null ? k0VarR2.F.f378c : null;
            g1Var.f379d = k1Var;
        }
        boolean zD3 = g1Var.d(16);
        boolean zD4 = g1Var.d(1024);
        this.G.j();
        if (this.f411j == null && g1Var.d(512)) {
            Y(this);
        }
        if (zD == zD3 && zD2 == zD4) {
            return;
        }
        j1.a rectManager = ((c1.w) l.r(this)).getRectManager();
        rectManager.getClass();
        if (F()) {
            f0.a0 a0Var = rectManager.f1793a;
            int i11 = this.f406e & 67108863;
            long[] jArr = (long[]) a0Var.f1141b;
            int i12 = a0Var.f1140a;
            for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
                int i14 = i13 + 2;
                long j4 = jArr[i14];
                if ((((int) j4) & 67108863) == i11) {
                    jArr[i14] = ((zD3 ? 1L : 0L) * Long.MIN_VALUE) | (4611686018427387903L & j4) | ((zD4 ? 1L : 0L) * 4611686018427387904L);
                    return;
                }
            }
        }
    }

    public final void d(r1 r1Var) {
        k0 k0Var;
        i0.c cVar;
        i1.i iVarT;
        if (this.f417p != null) {
            y0.a.b("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        k0 k0Var2 = this.f416o;
        if (k0Var2 != null && !p3.g.a(k0Var2.f417p, r1Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(r1Var);
            sb.append(") than the parent's owner(");
            k0 k0VarR = r();
            sb.append(k0VarR != null ? k0VarR.f417p : null);
            sb.append("). This tree: ");
            sb.append(g(0));
            sb.append(" Parent tree: ");
            k0 k0Var3 = this.f416o;
            sb.append(k0Var3 != null ? k0Var3.g(0) : null);
            y0.a.b(sb.toString());
        }
        k0 k0VarR2 = r();
        n0 n0Var = this.G;
        if (k0VarR2 == null) {
            n0Var.f469p.f318r = true;
            w0 w0Var = n0Var.f470q;
            if (w0Var != null) {
                w0Var.f553s = t0.f515d;
            }
        }
        g1 g1Var = this.F;
        g1Var.f379d.f430s = k0VarR2 != null ? k0VarR2.F.f378c : null;
        this.f417p = r1Var;
        this.f418q = (k0VarR2 != null ? k0VarR2.f418q : -1) + 1;
        h0.m mVar = this.L;
        if (mVar != null) {
            c(mVar);
        }
        this.L = null;
        c1.w wVar = (c1.w) r1Var;
        wVar.getLayoutNodes().g(this.f406e, this);
        k0 k0Var4 = this.f416o;
        if (k0Var4 == null || (k0Var = k0Var4.f411j) == null) {
            k0Var = this.f411j;
        }
        Y(k0Var);
        if (this.f411j == null && g1Var.d(512)) {
            Y(this);
        }
        if (!this.O) {
            for (h0.l lVar = g1Var.f381f; lVar != null; lVar = lVar.f1359i) {
                lVar.P();
            }
        }
        x.e eVar = (x.e) this.f413l.f334e;
        Object[] objArr = eVar.f3741d;
        int i4 = eVar.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((k0) objArr[i5]).d(r1Var);
        }
        if (!this.O) {
            g1Var.e();
        }
        B();
        if (k0VarR2 != null) {
            k0VarR2.B();
        }
        n0Var.j();
        if (!this.O && g1Var.d(8)) {
            D();
        }
        wVar.getClass();
        if (!c1.w.g() || (cVar = wVar.H) == null || (iVarT = t()) == null || !iVarT.f1665d.b(i1.r.f1719q)) {
            return;
        }
        cVar.f1620g.a(this.f406e);
        cVar.f1614a.i(cVar.f1616c, this.f406e, true);
    }

    public final void e() {
        this.D = this.C;
        this.C = g0.f374f;
        x.e eVarV = v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var = (k0) objArr[i5];
            if (k0Var.C != g0.f374f) {
                k0Var.e();
            }
        }
    }

    public final void f() {
        this.D = this.C;
        this.C = g0.f374f;
        x.e eVarV = v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var = (k0) objArr[i5];
            if (k0Var.C == g0.f373e) {
                k0Var.f();
            }
        }
    }

    public final String g(int i4) {
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < i4; i5++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        x.e eVarV = v();
        Object[] objArr = eVarV.f3741d;
        int i6 = eVarV.f3743f;
        for (int i7 = 0; i7 < i6; i7++) {
            sb.append(((k0) objArr[i7]).g(i4 + 1));
        }
        String string = sb.toString();
        if (i4 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        p3.g.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void h() {
        i0.c cVar;
        l0 l0Var;
        r1 r1Var = this.f417p;
        if (r1Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            k0 k0VarR = r();
            sb.append(k0VarR != null ? k0VarR.g(0) : null);
            y0.a.c(sb.toString());
            throw new d3.d();
        }
        k0 k0VarR2 = r();
        n0 n0Var = this.G;
        if (k0VarR2 != null) {
            k0VarR2.z();
            k0VarR2.B();
            a1 a1Var = n0Var.f469p;
            g0 g0Var = g0.f374f;
            a1Var.f315o = g0Var;
            w0 w0Var = n0Var.f470q;
            if (w0Var != null) {
                w0Var.f547m = g0Var;
            }
        }
        l0 l0Var2 = n0Var.f469p.f323w;
        l0Var2.f441b = true;
        l0Var2.f442c = false;
        l0Var2.f443d = false;
        l0Var2.f444e = false;
        l0Var2.f445f = null;
        w0 w0Var2 = n0Var.f470q;
        if (w0Var2 != null && (l0Var = w0Var2.f554t) != null) {
            l0Var.f441b = true;
            l0Var.f442c = false;
            l0Var.f443d = false;
            l0Var.f444e = false;
            l0Var.f445f = null;
        }
        g1 g1Var = this.F;
        h0.l lVar = g1Var.f380e;
        k1 k1Var = g1Var.f378c.f429r;
        for (k1 k1Var2 = g1Var.f379d; !p3.g.a(k1Var2, k1Var) && k1Var2 != null; k1Var2 = k1Var2.f429r) {
            k1Var2.L0();
        }
        for (h0.l lVar2 = lVar; lVar2 != null; lVar2 = lVar2.f1358h) {
            if (lVar2.f1367q) {
                lVar2.W();
            }
        }
        this.f419r = true;
        x.e eVar = (x.e) this.f413l.f334e;
        Object[] objArr = eVar.f3741d;
        int i4 = eVar.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((k0) objArr[i5]).h();
        }
        this.f419r = false;
        while (lVar != null) {
            if (lVar.f1367q) {
                lVar.Q();
            }
            lVar = lVar.f1358h;
        }
        c1.w wVar = (c1.w) r1Var;
        wVar.getLayoutNodes().f(this.f406e);
        y0 y0Var = wVar.Q;
        m mVar = y0Var.f564b;
        ((a1.d) mVar.f449a).k(this);
        ((a1.d) mVar.f450b).k(this);
        ((a1.d) mVar.f451c).k(this);
        ((x.e) y0Var.f567e.f334e).j(this);
        wVar.I = true;
        wVar.getRectManager().j(this);
        if (c1.w.g() && (cVar = wVar.H) != null && cVar.f1620g.e(this.f406e)) {
            cVar.f1614a.i(cVar.f1616c, this.f406e, false);
        }
        this.f417p = null;
        this.f407f = 9223372034707292159L;
        Y(null);
        this.f418q = 0;
        a1 a1Var2 = n0Var.f469p;
        a1Var2.f312l = Integer.MAX_VALUE;
        a1Var2.f311k = Integer.MAX_VALUE;
        a1Var2.f318r = false;
        w0 w0Var3 = n0Var.f470q;
        if (w0Var3 != null) {
            w0Var3.f546l = Integer.MAX_VALUE;
            w0Var3.f545k = Integer.MAX_VALUE;
            w0Var3.f553s = t0.f517f;
        }
        if (g1Var.d(8)) {
            i1.i iVar = this.f421t;
            this.f421t = null;
            this.f420s = false;
            wVar.getSemanticsOwner().b(this, iVar);
            wVar.y();
        }
    }

    public final void i(n0.j jVar, q0.b bVar) {
        try {
            this.F.f379d.l0(jVar, bVar);
        } catch (Throwable th) {
            V(th);
            throw null;
        }
    }

    public final List k() {
        w0 w0Var = this.G.f470q;
        p3.g.b(w0Var);
        x.e eVar = w0Var.f555u;
        n0 n0Var = w0Var.f543i;
        n0Var.f454a.l();
        if (!w0Var.f556v) {
            return eVar.f();
        }
        k0 k0Var = n0Var.f454a;
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            if (eVar.f3743f <= i5) {
                w0 w0Var2 = k0Var2.G.f470q;
                p3.g.b(w0Var2);
                eVar.b(w0Var2);
            } else {
                w0 w0Var3 = k0Var2.G.f470q;
                p3.g.b(w0Var3);
                Object[] objArr2 = eVar.f3741d;
                Object obj = objArr2[i5];
                objArr2[i5] = w0Var3;
            }
        }
        eVar.l(((x.b) k0Var.l()).f3735d.f3743f, eVar.f3743f);
        w0Var.f556v = false;
        return eVar.f();
    }

    public final List l() {
        return v().f();
    }

    public final List m() {
        return ((x.e) this.f413l.f334e).f();
    }

    public final boolean n() {
        return this.G.f469p.f321u;
    }

    public final boolean o() {
        return this.G.f469p.f320t;
    }

    public final g0 p() {
        return this.G.f469p.f315o;
    }

    public final g0 q() {
        g0 g0Var;
        w0 w0Var = this.G.f470q;
        return (w0Var == null || (g0Var = w0Var.f547m) == null) ? g0.f374f : g0Var;
    }

    public final k0 r() {
        k0 k0Var = this.f416o;
        while (k0Var != null && k0Var.f405d) {
            k0Var = k0Var.f416o;
        }
        return k0Var;
    }

    public final int s() {
        return this.G.f469p.f312l;
    }

    public final i1.i t() {
        if (F() && !this.O && this.F.d(8)) {
            return this.f421t;
        }
        return null;
    }

    public final String toString() {
        return c1.k0.s(this) + " children: " + ((x.b) l()).f3735d.f3743f + " measurePolicy: " + this.f425x + " deactivated: " + this.O;
    }

    public final x.e u() {
        boolean z4 = this.f424w;
        x.e eVar = this.f423v;
        if (z4) {
            eVar.g();
            eVar.d(eVar.f3743f, v());
            e3.l.X(eVar.f3741d, R, 0, eVar.f3743f);
            this.f424w = false;
        }
        return eVar;
    }

    public final x.e v() {
        b0();
        if (this.f412k == 0) {
            return (x.e) this.f413l.f334e;
        }
        x.e eVar = this.f414m;
        p3.g.b(eVar);
        return eVar;
    }

    @Override // b1.s1
    public final boolean w() {
        return F();
    }

    public final void x(long j4, q qVar, int i4, boolean z4) {
        g1 g1Var = this.F;
        k1 k1Var = g1Var.f379d;
        n0.w wVar = k1.L;
        g1Var.f379d.x0(k1.N, k1Var.p0(j4), qVar, i4, z4);
    }

    public final void y(int i4, k0 k0Var) {
        if (k0Var.f416o != null && k0Var.f417p != null) {
            y0.a.b(j(k0Var));
        }
        k0Var.f416o = this;
        d1 d1Var = this.f413l;
        ((x.e) d1Var.f334e).a(i4, k0Var);
        ((i0) d1Var.f335f).a();
        L();
        if (k0Var.f405d) {
            this.f412k++;
        }
        E();
        r1 r1Var = this.f417p;
        if (r1Var != null) {
            k0Var.d(r1Var);
        }
        if (k0Var.G.f465l > 0) {
            n0 n0Var = this.G;
            n0Var.d(n0Var.f465l + 1);
        }
        if (k0Var.N > 0) {
            X(this.N + 1);
        }
    }

    public final void z() {
        if (this.J) {
            g1 g1Var = this.F;
            k1 k1Var = g1Var.f378c;
            k1 k1Var2 = g1Var.f379d.f430s;
            this.I = null;
            while (true) {
                if (p3.g.a(k1Var, k1Var2)) {
                    break;
                }
                if ((k1Var != null ? k1Var.K : null) != null) {
                    this.I = k1Var;
                    break;
                }
                k1Var = k1Var != null ? k1Var.f430s : null;
            }
        }
        k1 k1Var3 = this.I;
        if (k1Var3 != null && k1Var3.K == null) {
            throw c.d("layer was not set");
        }
        if (k1Var3 != null) {
            k1Var3.z0();
            return;
        }
        k0 k0VarR = r();
        if (k0VarR != null) {
            k0VarR.z();
        }
    }

    public k0(int i4, boolean z4) {
        this.f405d = z4;
        this.f406e = i4;
        this.f407f = 9223372034707292159L;
        this.f408g = 0L;
        this.f409h = 9223372034707292159L;
        this.f410i = true;
        int i5 = 0;
        this.f413l = new d1(i5, new x.e(new k0[16]), new i0(i5, this));
        this.f423v = new x.e(new k0[16]);
        this.f424w = true;
        this.f425x = P;
        this.f426y = l.f439b;
        this.f427z = w1.i.f3639d;
        this.A = Q;
        v.a0.f3133b.getClass();
        this.B = v.z.f3449b;
        g0 g0Var = g0.f374f;
        this.C = g0Var;
        this.D = g0Var;
        this.F = new g1(this);
        this.G = new n0(this);
        this.J = true;
        this.K = h0.j.f1353a;
    }
}
