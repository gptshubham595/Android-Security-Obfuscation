package b1;

import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a1 extends z0.d0 implements z0.y, b, c1 {
    public float D;
    public boolean E;
    public o3.c F;
    public boolean I;

    /* renamed from: i, reason: collision with root package name */
    public final n0 f309i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f310j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f313m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f314n;

    /* renamed from: q, reason: collision with root package name */
    public o3.c f317q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f318r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f319s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f320t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f321u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f322v;

    /* renamed from: z, reason: collision with root package name */
    public boolean f326z;

    /* renamed from: k, reason: collision with root package name */
    public int f311k = Integer.MAX_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public int f312l = Integer.MAX_VALUE;

    /* renamed from: o, reason: collision with root package name */
    public g0 f315o = g0.f374f;

    /* renamed from: p, reason: collision with root package name */
    public long f316p = 0;

    /* renamed from: w, reason: collision with root package name */
    public final l0 f323w = new l0(this, 0);

    /* renamed from: x, reason: collision with root package name */
    public final x.e f324x = new x.e(new a1[16]);

    /* renamed from: y, reason: collision with root package name */
    public boolean f325y = true;
    public long A = w1.b.b(0, 0, 15);
    public final z0 B = new z0(this, 1);
    public final z0 C = new z0(this, 0);
    public long G = 0;
    public final z0 H = new z0(this, 2);

    public a1(n0 n0Var) {
        this.f309i = n0Var;
    }

    @Override // b1.b
    public final s E() {
        return this.f309i.f454a.F.f378c;
    }

    @Override // b1.b
    public final void F() {
        k0.S(this.f309i.f454a, false, 7);
    }

    @Override // z0.d0
    public final int K() {
        return this.f309i.a().K();
    }

    @Override // z0.d0
    public final int L() {
        return this.f309i.a().L();
    }

    @Override // z0.d0
    public final void O(long j4, float f4, o3.c cVar) throws Throwable {
        boolean z4;
        z0.c0 placementScope;
        n0 n0Var = this.f309i;
        k0 k0Var = n0Var.f454a;
        boolean z5 = true;
        try {
            this.f319s = true;
            if (!o1.b.j(j4, this.f316p) || this.I) {
                if (n0Var.f464k || n0Var.f463j || this.I) {
                    this.f321u = true;
                    this.I = false;
                }
                U();
            }
            w0 w0Var = n0Var.f470q;
            if (w0Var != null) {
                n0 n0Var2 = w0Var.f543i;
                if (l.m(n0Var2.f454a)) {
                    z4 = true;
                } else {
                    if (w0Var.f553s == t0.f517f && !n0Var2.f455b) {
                        n0Var2.f456c = true;
                    }
                    z4 = n0Var2.f456c;
                }
                if (z4) {
                    k1 k1Var = n0Var.a().f430s;
                    if (k1Var == null || (placementScope = k1Var.f504n) == null) {
                        placementScope = ((c1.w) l.r(k0Var)).getPlacementScope();
                    }
                    w0 w0Var2 = n0Var.f470q;
                    p3.g.b(w0Var2);
                    k0 k0VarR = k0Var.r();
                    if (k0VarR != null) {
                        k0VarR.G.f461h = 0;
                    }
                    w0Var2.f546l = Integer.MAX_VALUE;
                    z0.c0.h(placementScope, w0Var2, (int) (j4 >> 32), (int) (4294967295L & j4));
                }
            }
            w0 w0Var3 = n0Var.f470q;
            if (w0Var3 == null || w0Var3.f548n) {
                z5 = false;
            }
            if (z5) {
                y0.a.b("Error: Placement happened before lookahead.");
            }
            X(j4, cVar);
        } catch (Throwable th) {
            k0Var.V(th);
            throw null;
        }
    }

    public final List R() {
        n0 n0Var = this.f309i;
        n0Var.f454a.b0();
        boolean z4 = this.f325y;
        x.e eVar = this.f324x;
        if (!z4) {
            return eVar.f();
        }
        k0 k0Var = n0Var.f454a;
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            if (eVar.f3743f <= i5) {
                eVar.b(k0Var2.G.f469p);
            } else {
                a1 a1Var = k0Var2.G.f469p;
                Object[] objArr2 = eVar.f3741d;
                Object obj = objArr2[i5];
                objArr2[i5] = a1Var;
            }
        }
        eVar.l(((x.b) k0Var.l()).f3735d.f3743f, eVar.f3743f);
        this.f325y = false;
        return eVar.f();
    }

    public final void S() {
        boolean z4 = this.f318r;
        this.f318r = true;
        k0 k0Var = this.f309i.f454a;
        g1 g1Var = k0Var.F;
        if (!z4) {
            g1Var.f378c.F0();
            if (k0Var.o()) {
                k0.S(k0Var, true, 6);
            } else if (k0Var.G.f458e) {
                k0.Q(k0Var, true, 6);
            }
        }
        k1 k1Var = g1Var.f378c.f429r;
        for (k1 k1Var2 = g1Var.f379d; !p3.g.a(k1Var2, k1Var) && k1Var2 != null; k1Var2 = k1Var2.f429r) {
            if (k1Var2.J) {
                k1Var2.z0();
            }
        }
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            if (k0Var2.s() != Integer.MAX_VALUE) {
                k0Var2.G.f469p.S();
                k0.T(k0Var2);
            }
        }
    }

    public final void T() {
        if (this.f318r) {
            this.f318r = false;
            n0 n0Var = this.f309i;
            g1 g1Var = n0Var.f454a.F;
            k1 k1Var = g1Var.f378c.f429r;
            for (k1 k1Var2 = g1Var.f379d; !p3.g.a(k1Var2, k1Var) && k1Var2 != null; k1Var2 = k1Var2.f429r) {
                h0.l lVarU0 = k1Var2.u0(l1.f(1048576));
                if (lVarU0 != null && (lVarU0.f1354d.f1357g & 1048576) != 0) {
                    boolean zF = l1.f(1048576);
                    h0.l lVarS0 = k1Var2.s0();
                    if (zF || (lVarS0 = lVarS0.f1358h) != null) {
                        for (h0.l lVarU02 = k1Var2.u0(zF); lVarU02 != null && (lVarU02.f1357g & 1048576) != 0; lVarU02 = lVarU02.f1359i) {
                            if ((lVarU02.f1356f & 1048576) != 0) {
                                h0.l lVarE = lVarU02;
                                x.e eVar = null;
                                while (lVarE != null) {
                                    if ((lVarE.f1356f & 1048576) != 0 && (lVarE instanceof k)) {
                                        int i4 = 0;
                                        for (h0.l lVar = null; lVar != null; lVar = lVar.f1359i) {
                                            if ((lVar.f1356f & 1048576) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    lVarE = lVar;
                                                } else {
                                                    if (eVar == null) {
                                                        eVar = new x.e(new h0.l[16]);
                                                    }
                                                    if (lVarE != null) {
                                                        eVar.b(lVarE);
                                                        lVarE = null;
                                                    }
                                                    eVar.b(lVar);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    lVarE = l.e(eVar);
                                }
                            }
                            if (lVarU02 != lVarS0) {
                            }
                        }
                    }
                }
                k1Var2.L0();
            }
            x.e eVarV = n0Var.f454a.v();
            Object[] objArr = eVarV.f3741d;
            int i5 = eVarV.f3743f;
            for (int i6 = 0; i6 < i5; i6++) {
                ((k0) objArr[i6]).G.f469p.T();
            }
        }
    }

    public final void U() {
        n0 n0Var = this.f309i;
        if (n0Var.f465l > 0) {
            x.e eVarV = n0Var.f454a.v();
            Object[] objArr = eVarV.f3741d;
            int i4 = eVarV.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                k0 k0Var = (k0) objArr[i5];
                n0 n0Var2 = k0Var.G;
                boolean z4 = n0Var2.f463j;
                a1 a1Var = n0Var2.f469p;
                if ((z4 || n0Var2.f464k) && !a1Var.f321u) {
                    k0Var.R(false);
                }
                a1Var.U();
            }
        }
    }

    public final void V() {
        this.E = true;
        n0 n0Var = this.f309i;
        k0 k0VarR = n0Var.f454a.r();
        float f4 = E().C;
        k0 k0Var = n0Var.f454a;
        g1 g1Var = k0Var.F;
        k1 k1Var = g1Var.f379d;
        s sVar = g1Var.f378c;
        while (k1Var != sVar) {
            p3.g.c(k1Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            z zVar = (z) k1Var;
            f4 += zVar.C;
            k1Var = zVar.f429r;
        }
        if (f4 != this.D) {
            this.D = f4;
            if (k0VarR != null) {
                k0VarR.L();
            }
            if (k0VarR != null) {
                k0VarR.z();
            }
        }
        if (this.f318r) {
            k0Var.F.f378c.F0();
        } else {
            if (k0VarR != null) {
                k0VarR.z();
            }
            S();
            if (this.f310j && k0VarR != null) {
                k0VarR.R(false);
            }
        }
        if (k0VarR != null) {
            n0 n0Var2 = k0VarR.G;
            if (!this.f310j && n0Var2.f457d == e0.f344f) {
                if (this.f312l != Integer.MAX_VALUE) {
                    y0.a.b("Place was called on a node which was placed already");
                }
                int i4 = n0Var2.f462i;
                this.f312l = i4;
                n0Var2.f462i = i4 + 1;
            }
        } else {
            this.f312l = 0;
        }
        h();
    }

    public final void W(long j4) {
        n0 n0Var = this.f309i;
        e0 e0Var = n0Var.f457d;
        k0 k0Var = n0Var.f454a;
        e0 e0Var2 = e0.f346h;
        if (e0Var != e0Var2) {
            y0.a.b("layout state is not idle before measure starts");
        }
        this.A = j4;
        e0 e0Var3 = e0.f342d;
        n0Var.f457d = e0Var3;
        this.f320t = false;
        t1 snapshotObserver = ((c1.w) l.r(k0Var)).getSnapshotObserver();
        snapshotObserver.a(k0Var, snapshotObserver.f521c, this.B);
        if (n0Var.f457d == e0Var3) {
            this.f321u = true;
            this.f322v = true;
            n0Var.f457d = e0Var2;
        }
    }

    public final void X(long j4, o3.c cVar) {
        n0 n0Var = this.f309i;
        k0 k0Var = n0Var.f454a;
        k0 k0Var2 = n0Var.f454a;
        if (k0Var.O) {
            y0.a.a("place is called on a deactivated node");
        }
        n0Var.f457d = e0.f344f;
        this.f316p = j4;
        this.f317q = cVar;
        this.E = false;
        r1 r1VarR = l.r(k0Var2);
        if (this.f321u || !this.f318r) {
            this.f323w.f444e = false;
            n0Var.f(false);
            this.F = cVar;
            this.G = j4;
            t1 snapshotObserver = ((c1.w) r1VarR).getSnapshotObserver();
            snapshotObserver.a(k0Var2, snapshotObserver.f524f, this.H);
        } else {
            k1 k1VarA = n0Var.a();
            k1VarA.J0(o1.b.q(j4, k1VarA.f3857h), 0.0f, cVar);
            V();
        }
        n0Var.f457d = e0.f346h;
        this.f314n = true;
    }

    public final boolean Y(long j4) throws Throwable {
        n0 n0Var = this.f309i;
        k0 k0Var = n0Var.f454a;
        k0 k0Var2 = n0Var.f454a;
        try {
            if (k0Var.O) {
                y0.a.a("measure is called on a deactivated node");
            }
            r1 r1VarR = l.r(k0Var2);
            k0 k0VarR = k0Var2.r();
            boolean z4 = true;
            k0Var2.E = k0Var2.E || (k0VarR != null && k0VarR.E);
            if (!k0Var2.o() && w1.a.b(this.f3856g, j4)) {
                ((c1.w) r1VarR).k(k0Var2, false);
                k0Var2.U();
                return false;
            }
            this.f323w.f443d = false;
            x.e eVarV = k0Var2.v();
            Object[] objArr = eVarV.f3741d;
            int i4 = eVarV.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                ((k0) objArr[i5]).G.f469p.f323w.getClass();
            }
            this.f313m = true;
            long j5 = n0Var.a().f3855f;
            Q(j4);
            W(j4);
            if (o.d.m(n0Var.a().f3855f, j5) && n0Var.a().f3853d == this.f3853d && n0Var.a().f3854e == this.f3854e) {
                z4 = false;
            }
            P((n0Var.a().f3854e & 4294967295L) | (n0Var.a().f3853d << 32));
            return z4;
        } catch (Throwable th) {
            k0Var.V(th);
            throw null;
        }
    }

    @Override // b1.b
    public final l0 a() {
        return this.f323w;
    }

    @Override // z0.y
    public final z0.d0 c(long j4) throws Throwable {
        g0 g0Var;
        n0 n0Var = this.f309i;
        k0 k0Var = n0Var.f454a;
        g0 g0Var2 = k0Var.C;
        g0 g0Var3 = g0.f374f;
        if (g0Var2 == g0Var3) {
            k0Var.e();
        }
        if (l.m(n0Var.f454a)) {
            w0 w0Var = n0Var.f470q;
            p3.g.b(w0Var);
            w0Var.f547m = g0Var3;
            w0Var.c(j4);
        }
        k0 k0Var2 = n0Var.f454a;
        k0 k0VarR = k0Var2.r();
        if (k0VarR != null) {
            n0 n0Var2 = k0VarR.G;
            if (this.f315o != g0Var3 && !k0Var2.E) {
                y0.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = n0Var2.f457d.ordinal();
            if (iOrdinal == 0) {
                g0Var = g0.f372d;
            } else {
                if (iOrdinal != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + n0Var2.f457d);
                }
                g0Var = g0.f373e;
            }
            this.f315o = g0Var;
        } else {
            this.f315o = g0Var3;
        }
        Y(j4);
        return this;
    }

    @Override // b1.b
    public final b e() {
        n0 n0Var;
        k0 k0VarR = this.f309i.f454a.r();
        if (k0VarR == null || (n0Var = k0VarR.G) == null) {
            return null;
        }
        return n0Var.f469p;
    }

    @Override // b1.b
    public final void h() {
        this.f326z = true;
        l0 l0Var = this.f323w;
        l0Var.h();
        boolean z4 = this.f321u;
        n0 n0Var = this.f309i;
        if (z4) {
            x.e eVarV = n0Var.f454a.v();
            Object[] objArr = eVarV.f3741d;
            int i4 = eVarV.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                k0 k0Var = (k0) objArr[i5];
                if (k0Var.o() && k0Var.p() == g0.f372d && k0.M(k0Var)) {
                    k0.S(n0Var.f454a, false, 7);
                }
            }
        }
        if (this.f322v || (!E().f503m && this.f321u)) {
            this.f321u = false;
            e0 e0Var = n0Var.f457d;
            n0Var.f457d = e0.f344f;
            n0Var.g(false);
            k0 k0Var2 = n0Var.f454a;
            t1 snapshotObserver = ((c1.w) l.r(k0Var2)).getSnapshotObserver();
            snapshotObserver.a(k0Var2, snapshotObserver.f523e, this.C);
            n0Var.f457d = e0Var;
            if (E().f503m && n0Var.f463j) {
                requestLayout();
            }
            this.f322v = false;
        }
        if (l0Var.f441b && l0Var.e()) {
            l0Var.g();
        }
        this.f326z = false;
    }

    @Override // b1.b
    public final boolean j() {
        return this.f318r;
    }

    @Override // z0.y
    public final Object n() {
        return null;
    }

    @Override // b1.b
    public final void p(a aVar) {
        x.e eVarV = this.f309i.f454a.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            aVar.h(((k0) objArr[i5]).G.f469p);
        }
    }

    @Override // b1.b
    public final void requestLayout() {
        this.f309i.f454a.R(false);
    }

    @Override // b1.c1
    public final void y() {
        this.f309i.a().getClass();
    }
}
