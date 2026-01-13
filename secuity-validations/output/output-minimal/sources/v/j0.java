package v;

import d0.j;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j0 {
    public static final boolean a(n2 n2Var, d0 d0Var) {
        v3.n.c(d0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return n2Var.containsKey(d0Var);
    }

    public static final Object b(n2 n2Var, d0 d0Var) {
        v3.n.c(d0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object objA = n2Var.get(d0Var);
        if (objA == null) {
            objA = d0Var.a();
        }
        return ((y4) objA).a(n2Var);
    }

    public static final n2 c(t2[] t2VarArr, n2 n2Var, n2 n2Var2) {
        j.a aVarV = d0.k.a().builder();
        for (t2 t2Var : t2VarArr) {
            d0 d0VarB = t2Var.b();
            v3.n.c(d0VarB, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            s2 s2Var = (s2) d0VarB;
            if (t2Var.a() || !a(n2Var, s2Var)) {
                y4 y4Var = (y4) n2Var2.get(s2Var);
                v3.n.c(t2Var, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarV.put(s2Var, s2Var.b(t2Var, y4Var));
            }
        }
        return aVarV.i();
    }

    public static /* synthetic */ n2 d(t2[] t2VarArr, n2 n2Var, n2 n2Var2, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            n2Var2 = d0.k.a();
        }
        return c(t2VarArr, n2Var, n2Var2);
    }
}
