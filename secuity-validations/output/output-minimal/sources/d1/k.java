package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(x.c cVar, k.c cVar2, boolean z4) {
        x.c cVarE = e(j(cVar2), z4);
        int iK = cVarE.k() - 1;
        Object[] objArr = cVarE.f5856m;
        if (iK < objArr.length) {
            while (iK >= 0) {
                cVar.b(((g0) objArr[iK]).r0().k());
                iK--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final b0 d(k.c cVar) {
        if ((c1.a(2) & cVar.X0()) != 0) {
            if (cVar instanceof b0) {
                return (b0) cVar;
            }
            if (cVar instanceof l) {
                k.c cVarX1 = ((l) cVar).x1();
                while (cVarX1 != 0) {
                    if (cVarX1 instanceof b0) {
                        return (b0) cVarX1;
                    }
                    cVarX1 = (!(cVarX1 instanceof l) || (c1.a(2) & cVarX1.X0()) == 0) ? cVarX1.T0() : ((l) cVarX1).x1();
                }
            }
        }
        return null;
    }

    private static final x.c e(g0 g0Var, boolean z4) {
        return z4 ? g0Var.E0() : g0Var.F0();
    }

    public static final boolean f(j jVar, int i5) {
        return (jVar.X().S0() & i5) != 0;
    }

    public static final boolean g(j jVar) {
        return jVar.X() == jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k.c h(x.c cVar) {
        if (cVar == null || cVar.k() == 0) {
            return null;
        }
        return (k.c) cVar.p(cVar.k() - 1);
    }

    public static final a1 i(j jVar, int i5) {
        a1 a1VarU0 = jVar.X().U0();
        v3.n.b(a1VarU0);
        if (a1VarU0.g2() != jVar || !d1.i(i5)) {
            return a1VarU0;
        }
        a1 a1VarH2 = a1VarU0.h2();
        v3.n.b(a1VarH2);
        return a1VarH2;
    }

    public static final g0 j(j jVar) {
        a1 a1VarU0 = jVar.X().U0();
        if (a1VarU0 != null) {
            return a1VarU0.e1();
        }
        a1.a.c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new i3.f();
    }

    public static final k1 k(j jVar) {
        k1 k1VarW0 = j(jVar).w0();
        if (k1VarW0 != null) {
            return k1VarW0;
        }
        a1.a.c("This node does not have an owner.");
        throw new i3.f();
    }

    public static final k1.m l(j jVar) {
        return j(jVar);
    }
}
