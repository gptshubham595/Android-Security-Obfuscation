package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h0 {
    public static final void c(final t2 t2Var, final u3.p pVar, l lVar, final int i5) {
        l lVarY = lVar.y(-149765515);
        if (v.L()) {
            v.U(-149765515, i5, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:387)");
        }
        lVarY.S(t2Var);
        pVar.f(lVarY, Integer.valueOf((i5 >> 3) & 14));
        lVarY.F();
        if (v.L()) {
            v.T();
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new u3.p() { // from class: v.f0
                @Override // u3.p
                public final Object f(Object obj, Object obj2) {
                    return h0.f(t2Var, pVar, i5, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void d(final t2[] t2VarArr, final u3.p pVar, l lVar, final int i5) {
        l lVarY = lVar.y(415205898);
        if (v.L()) {
            v.U(415205898, i5, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:367)");
        }
        lVarY.Q(t2VarArr);
        pVar.f(lVarY, Integer.valueOf((i5 >> 3) & 14));
        lVarY.s();
        if (v.L()) {
            v.T();
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new u3.p() { // from class: v.g0
                @Override // u3.p
                public final Object f(Object obj, Object obj2) {
                    return h0.e(t2VarArr, pVar, i5, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x e(t2[] t2VarArr, u3.p pVar, int i5, l lVar, int i6) {
        d(t2VarArr, pVar, lVar, x2.a(i5 | 1));
        return i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x f(t2 t2Var, u3.p pVar, int i5, l lVar, int i6) {
        c(t2Var, pVar, lVar, x2.a(i5 | 1));
        return i3.x.f2830a;
    }

    public static final s2 g(j4 j4Var, u3.a aVar) {
        return new x0(j4Var, aVar);
    }

    public static /* synthetic */ s2 h(j4 j4Var, u3.a aVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j4Var = k4.i();
        }
        return g(j4Var, aVar);
    }

    public static final s2 i(u3.l lVar) {
        return new n0(lVar);
    }

    public static final s2 j(u3.a aVar) {
        return new u4(aVar);
    }
}
