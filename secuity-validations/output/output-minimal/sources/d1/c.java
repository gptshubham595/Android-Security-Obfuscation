package d1;

import i0.k;
import java.util.HashSet;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c extends k.c implements b0, r, u1, q1, c1.h, c1.j, n1, a0, t, n0.d, n0.k, n0.m, l1 {
    private k.b A;
    private boolean B;
    private c1.a C;
    private HashSet D;
    private b1.i E;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {
        a() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            c.this.B1();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {
        b() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            k.b bVarW1 = c.this.w1();
            v3.n.c(bVarW1, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((c1.d) bVarW1).d(c.this);
        }
    }

    public c(k.b bVar) {
        q1(d1.f(bVar));
        this.A = bVar;
        this.B = true;
        this.D = new HashSet();
    }

    private final void A1() {
        if (!c1()) {
            a1.a.b("unInitializeModifier called on unattached node");
        }
        k.b bVar = this.A;
        if ((c1.a(32) & X0()) != 0 && (bVar instanceof c1.d)) {
            ((c1.d) bVar).d(d.f1616a);
        }
        if ((c1.a(8) & X0()) != 0) {
            k.k(this).t();
        }
    }

    private final void x1(boolean z4) {
        if (!c1()) {
            a1.a.b("initializeModifier called on unattached node");
        }
        k.b bVar = this.A;
        if ((c1.a(32) & X0()) != 0 && (bVar instanceof c1.d)) {
            u1(new a());
        }
        if ((c1.a(4) & X0()) != 0 && !z4) {
            e0.a(this);
        }
        if ((c1.a(2) & X0()) != 0) {
            if (d.d(this)) {
                a1 a1VarU0 = U0();
                v3.n.b(a1VarU0);
                ((c0) a1VarU0).f3(this);
                a1VarU0.x2();
            }
            if (!z4) {
                e0.a(this);
                k.j(this).N0();
            }
        }
        c1.a(128);
        X0();
        c1.a(256);
        X0();
        c1.a(16);
        X0();
        if ((c1.a(8) & X0()) != 0) {
            k.k(this).t();
        }
    }

    @Override // d1.q1
    public void B0() {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        e.b.a(bVar);
        throw null;
    }

    public final void B1() {
        if (c1()) {
            this.D.clear();
            k.k(this).getSnapshotObserver().h(this, d.f1618c, new b());
        }
    }

    @Override // d1.r
    public void F(r0.c cVar) {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        e.b.a(bVar);
        throw null;
    }

    @Override // d1.r
    public void G0() {
        this.B = true;
        s.a(this);
    }

    @Override // d1.q1
    public void I(x0.n nVar, x0.p pVar, long j5) {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        e.b.a(bVar);
        throw null;
    }

    @Override // d1.q1
    public boolean I0() {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        e.b.a(bVar);
        throw null;
    }

    @Override // d1.n1
    public Object K(y1.d dVar, Object obj) {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        e.b.a(bVar);
        throw null;
    }

    @Override // d1.t
    public void N0(b1.i iVar) {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        e.b.a(bVar);
        throw null;
    }

    @Override // d1.l1
    public boolean T() {
        return c1();
    }

    @Override // d1.b0
    public b1.q W(androidx.compose.ui.layout.i iVar, b1.o oVar, long j5) {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        e.b.a(bVar);
        throw null;
    }

    @Override // d1.a0
    public void b0(b1.i iVar) {
        this.E = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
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
    @Override // c1.h, c1.j
    public Object d(c1.c cVar) {
        y0 y0VarR0;
        this.D.add(cVar);
        int iA = c1.a(32);
        if (!X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarZ0 = X().Z0();
        g0 g0VarJ = k.j(this);
        while (g0VarJ != null) {
            if ((g0VarJ.r0().k().S0() & iA) != 0) {
                while (cVarZ0 != null) {
                    if ((cVarZ0.X0() & iA) != 0) {
                        l lVarH = cVarZ0;
                        ?? cVar2 = 0;
                        while (lVarH != 0) {
                            if (lVarH instanceof c1.h) {
                                c1.h hVar = (c1.h) lVarH;
                                if (hVar.w().a(cVar)) {
                                    return hVar.w().b(cVar);
                                }
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar2 = cVar2;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar2 = cVar2;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar2.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar2.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar2 = cVar2;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = k.h(cVar2);
                        }
                    }
                    cVarZ0 = cVarZ0.Z0();
                }
            }
            g0VarJ = g0VarJ.x0();
            cVarZ0 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
        }
        return cVar.a().a();
    }

    @Override // i0.k.c
    public void f1() {
        x1(true);
    }

    @Override // i0.k.c
    public void g1() {
        A1();
    }

    @Override // n0.k
    public void i0(androidx.compose.ui.focus.f fVar) {
        k.b bVar = this.A;
        a1.a.b("applyFocusProperties called on wrong node");
        e.b.a(bVar);
        new n0.i(fVar);
        throw null;
    }

    @Override // n0.d
    public void n0(n0.n nVar) {
        k.b bVar = this.A;
        a1.a.b("onFocusEvent called on wrong node");
        e.b.a(bVar);
        throw null;
    }

    @Override // d1.u1
    public void q0(k1.b0 b0Var) {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        k1.k kVarC = ((k1.p) bVar).c();
        v3.n.c(b0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((k1.k) b0Var).c(kVarC);
    }

    @Override // d1.q1
    public boolean s0() {
        k.b bVar = this.A;
        v3.n.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        e.b.a(bVar);
        throw null;
    }

    public String toString() {
        return this.A.toString();
    }

    @Override // c1.h
    public c1.g w() {
        return c1.i.a();
    }

    public final k.b w1() {
        return this.A;
    }

    public final void y1() {
        this.B = true;
        s.a(this);
    }

    public final void z1(k.b bVar) {
        if (c1()) {
            A1();
        }
        this.A = bVar;
        q1(d1.f(bVar));
        if (c1()) {
            x1(false);
        }
    }

    @Override // d1.j
    public void z() {
    }

    @Override // d1.a0
    public void N(long j5) {
    }
}
