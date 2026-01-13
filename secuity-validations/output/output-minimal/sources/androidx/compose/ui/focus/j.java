package androidx.compose.ui.focus;

import android.os.Trace;
import d1.c1;
import d1.e1;
import d1.f1;
import d1.g0;
import d1.y0;
import i0.k;
import i3.x;
import v3.z;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j extends k.c implements d1.h, i, e1, c1.h {
    private final u3.p A;
    private final u3.l B;
    private boolean C;
    private boolean D;
    private n0.o E;
    private final boolean F;
    private int G;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f207a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f208b;

        static {
            int[] iArr = new int[n0.b.values().length];
            try {
                iArr[n0.b.f3551m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.b.f3553o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n0.b.f3552n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n0.b.f3554p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f207a = iArr;
            int[] iArr2 = new int[n0.o.values().length];
            try {
                iArr2[n0.o.f3564m.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[n0.o.f3566o.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[n0.o.f3565n.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[n0.o.f3567p.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f208b = iArr2;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ z f209n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ j f210o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z zVar, j jVar) {
            super(0);
            this.f209n = zVar;
            this.f210o = jVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return x.f2830a;
        }

        public final void c() {
            this.f209n.f5627m = this.f210o.B1();
        }
    }

    public /* synthetic */ j(int i5, u3.p pVar, u3.l lVar, v3.h hVar) {
        this(i5, pVar, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void A1(n0.n nVar, n0.n nVar2) {
        y0 y0VarR0;
        u3.p pVar;
        n0.j focusOwner = d1.k.k(this).getFocusOwner();
        j jVarL = focusOwner.l();
        if (!v3.n.a(nVar, nVar2) && (pVar = this.A) != null) {
            pVar.f(nVar, nVar2);
        }
        int iA = c1.a(4096);
        int iA2 = c1.a(1024);
        k.c cVarX = X();
        int i5 = iA | iA2;
        if (!X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarX2 = X();
        g0 g0VarJ = d1.k.j(this);
        loop0: while (g0VarJ != null) {
            if ((g0VarJ.r0().k().S0() & i5) != 0) {
                while (cVarX2 != null) {
                    if ((cVarX2.X0() & i5) != 0) {
                        if (cVarX2 != cVarX && (cVarX2.X0() & iA2) != 0) {
                            break loop0;
                        }
                        if ((cVarX2.X0() & iA) != 0) {
                            d1.l lVarH = cVarX2;
                            ?? cVar = 0;
                            while (lVarH != 0) {
                                if (lVarH instanceof n0.d) {
                                    n0.d dVar = (n0.d) lVarH;
                                    if (jVarL == focusOwner.l()) {
                                        dVar.n0(nVar2);
                                    }
                                } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                                    k.c cVarX1 = lVarH.x1();
                                    int i6 = 0;
                                    lVarH = lVarH;
                                    cVar = cVar;
                                    while (cVarX1 != null) {
                                        if ((cVarX1.X0() & iA) != 0) {
                                            i6++;
                                            cVar = cVar;
                                            if (i6 == 1) {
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
                                    if (i6 == 1) {
                                    }
                                }
                                lVarH = d1.k.h(cVar);
                            }
                        }
                    }
                    cVarX2 = cVarX2.Z0();
                }
            }
            g0VarJ = g0VarJ.x0();
            cVarX2 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
        }
        u3.l lVar = this.B;
        if (lVar != null) {
            lVar.i(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final f B1() {
        y0 y0VarR0;
        g gVar = new g();
        gVar.l(m.c(E1(), this));
        int iA = c1.a(2048);
        int iA2 = c1.a(1024);
        k.c cVarX = X();
        int i5 = iA | iA2;
        if (!X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarX2 = X();
        g0 g0VarJ = d1.k.j(this);
        while (g0VarJ != null) {
            if ((g0VarJ.r0().k().S0() & i5) != 0) {
                while (cVarX2 != null) {
                    if ((cVarX2.X0() & i5) != 0) {
                        if (cVarX2 != cVarX && (cVarX2.X0() & iA2) != 0) {
                            return gVar;
                        }
                        if ((cVarX2.X0() & iA) != 0) {
                            d1.l lVarH = cVarX2;
                            ?? cVar = 0;
                            while (lVarH != 0) {
                                if (lVarH instanceof n0.k) {
                                    ((n0.k) lVarH).i0(gVar);
                                } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                                    k.c cVarX1 = lVarH.x1();
                                    int i6 = 0;
                                    lVarH = lVarH;
                                    cVar = cVar;
                                    while (cVarX1 != null) {
                                        if ((cVarX1.X0() & iA) != 0) {
                                            i6++;
                                            cVar = cVar;
                                            if (i6 == 1) {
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
                                    if (i6 == 1) {
                                    }
                                }
                                lVarH = d1.k.h(cVar);
                            }
                        }
                    }
                    cVarX2 = cVarX2.Z0();
                }
            }
            g0VarJ = g0VarJ.x0();
            cVarX2 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
        }
        return gVar;
    }

    public final b1.c C1() {
        e.b.a(d(b1.d.a()));
        return null;
    }

    public n0.o D1() {
        y0 y0VarR0;
        if (!c1()) {
            return n0.o.f3567p;
        }
        n0.j focusOwner = d1.k.k(this).getFocusOwner();
        j jVarL = focusOwner.l();
        if (jVarL == null) {
            return n0.o.f3567p;
        }
        if (this == jVarL) {
            return focusOwner.r() ? n0.o.f3566o : n0.o.f3564m;
        }
        if (jVarL.c1()) {
            int iA = c1.a(1024);
            if (!jVarL.X().c1()) {
                a1.a.b("visitAncestors called on an unattached node");
            }
            k.c cVarZ0 = jVarL.X().Z0();
            g0 g0VarJ = d1.k.j(jVarL);
            while (g0VarJ != null) {
                if ((g0VarJ.r0().k().S0() & iA) != 0) {
                    while (cVarZ0 != null) {
                        if ((cVarZ0.X0() & iA) != 0) {
                            k.c cVarH = cVarZ0;
                            x.c cVar = null;
                            while (cVarH != null) {
                                if (cVarH instanceof j) {
                                    if (this == ((j) cVarH)) {
                                        return n0.o.f3565n;
                                    }
                                } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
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
                        cVarZ0 = cVarZ0.Z0();
                    }
                }
                g0VarJ = g0VarJ.x0();
                cVarZ0 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
            }
        }
        return n0.o.f3567p;
    }

    public int E1() {
        return this.G;
    }

    public final void F1() {
        f fVar;
        int i5 = a.f208b[D1().ordinal()];
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3 && i5 != 4) {
                throw new i3.l();
            }
            return;
        }
        z zVar = new z();
        f1.a(this, new b(zVar, this));
        Object obj = zVar.f5627m;
        if (obj == null) {
            v3.n.o("focusProperties");
            fVar = null;
        } else {
            fVar = (f) obj;
        }
        if (fVar.f()) {
            return;
        }
        d1.k.k(this).getFocusOwner().t(true);
    }

    public boolean G1(int i5) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean zI = false;
            if (!B1().f()) {
                Trace.endSection();
                return false;
            }
            int i6 = a.f207a[k.h(this, i5).ordinal()];
            if (i6 == 1) {
                zI = k.i(this);
            } else if (i6 == 2) {
                zI = true;
            } else if (i6 != 3 && i6 != 4) {
                throw new i3.l();
            }
            return zI;
        } finally {
            Trace.endSection();
        }
    }

    @Override // i0.k.c
    public boolean a1() {
        return this.F;
    }

    @Override // i0.k.c
    public void g1() {
        int i5 = a.f208b[D1().ordinal()];
        if (i5 == 1 || i5 == 2) {
            n0.j focusOwner = d1.k.k(this).getFocusOwner();
            focusOwner.s(true, true, false, androidx.compose.ui.focus.b.f174b.c());
            focusOwner.d();
        } else if (i5 != 3 && i5 != 4) {
            throw new i3.l();
        }
        this.E = null;
    }

    @Override // d1.e1
    public void h0() {
        F1();
    }

    @Override // i0.k.c
    public void h1() {
        if (i0.g.f2736i && D1().c()) {
            d1.k.k(this).getFocusOwner().s(true, true, true, androidx.compose.ui.focus.b.f174b.c());
        }
    }

    public /* synthetic */ j(int i5, u3.p pVar, u3.l lVar, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? m.f215a.a() : i5, (i6 & 2) != 0 ? null : pVar, (i6 & 4) != 0 ? null : lVar, null);
    }

    private j(int i5, u3.p pVar, u3.l lVar) {
        this.A = pVar;
        this.B = lVar;
        this.G = i5;
    }
}
