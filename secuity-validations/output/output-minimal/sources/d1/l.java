package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l extends k.c {
    private final int A = d1.g(this);
    private k.c B;

    private final void A1(int i5, k.c cVar) {
        int iX0 = X0();
        if ((i5 & c1.a(2)) == 0 || (c1.a(2) & iX0) == 0 || (this instanceof b0)) {
            return;
        }
        a1.a.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + cVar);
    }

    private final void z1(int i5, boolean z4) {
        k.c cVarT0;
        int iX0 = X0();
        q1(i5);
        if (iX0 != i5) {
            if (k.g(this)) {
                l1(i5);
            }
            if (c1()) {
                k.c cVarX = X();
                k.c cVarZ0 = this;
                while (cVarZ0 != null) {
                    i5 |= cVarZ0.X0();
                    cVarZ0.q1(i5);
                    if (cVarZ0 == cVarX) {
                        break;
                    } else {
                        cVarZ0 = cVarZ0.Z0();
                    }
                }
                if (z4 && cVarZ0 == cVarX) {
                    i5 = d1.h(cVarX);
                    cVarX.q1(i5);
                }
                int iS0 = i5 | ((cVarZ0 == null || (cVarT0 = cVarZ0.T0()) == null) ? 0 : cVarT0.S0());
                while (cVarZ0 != null) {
                    iS0 |= cVarZ0.X0();
                    cVarZ0.l1(iS0);
                    cVarZ0 = cVarZ0.Z0();
                }
            }
        }
    }

    @Override // i0.k.c
    public void d1() {
        super.d1();
        for (k.c cVarX1 = x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            cVarX1.v1(U0());
            if (!cVarX1.c1()) {
                cVarX1.d1();
            }
        }
    }

    @Override // i0.k.c
    public void e1() {
        for (k.c cVarX1 = x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            cVarX1.e1();
        }
        super.e1();
    }

    @Override // i0.k.c
    public void i1() {
        super.i1();
        for (k.c cVarX1 = x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            cVarX1.i1();
        }
    }

    @Override // i0.k.c
    public void j1() {
        for (k.c cVarX1 = x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            cVarX1.j1();
        }
        super.j1();
    }

    @Override // i0.k.c
    public void k1() {
        super.k1();
        for (k.c cVarX1 = x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            cVarX1.k1();
        }
    }

    @Override // i0.k.c
    public void m1(k.c cVar) {
        super.m1(cVar);
        for (k.c cVarX1 = x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            cVarX1.m1(cVar);
        }
    }

    @Override // i0.k.c
    public void v1(a1 a1Var) {
        super.v1(a1Var);
        for (k.c cVarX1 = x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            cVarX1.v1(a1Var);
        }
    }

    protected final j w1(j jVar) {
        k.c cVarX = jVar.X();
        if (cVarX != jVar) {
            k.c cVar = jVar instanceof k.c ? (k.c) jVar : null;
            k.c cVarZ0 = cVar != null ? cVar.Z0() : null;
            if (cVarX == X() && v3.n.a(cVarZ0, this)) {
                return jVar;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (cVarX.c1()) {
            a1.a.b("Cannot delegate to an already attached node");
        }
        cVarX.m1(X());
        int iX0 = X0();
        int iH = d1.h(cVarX);
        cVarX.q1(iH);
        A1(iH, cVarX);
        cVarX.n1(this.B);
        this.B = cVarX;
        cVarX.s1(this);
        z1(X0() | iH, false);
        if (c1()) {
            if ((iH & c1.a(2)) == 0 || (iX0 & c1.a(2)) != 0) {
                v1(U0());
            } else {
                y0 y0VarR0 = k.j(this).r0();
                X().v1(null);
                y0VarR0.C();
            }
            cVarX.d1();
            cVarX.j1();
            d1.a(cVarX);
        }
        return jVar;
    }

    public final k.c x1() {
        return this.B;
    }

    public final int y1() {
        return this.A;
    }
}
