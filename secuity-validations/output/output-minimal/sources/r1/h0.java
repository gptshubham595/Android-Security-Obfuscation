package r1;

import n1.m2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h0 {
    public static final n1.d a(g0 g0Var) {
        return g0Var.e().o(g0Var.g());
    }

    public static final n1.d b(g0 g0Var, int i5) {
        return g0Var.e().subSequence(m2.i(g0Var.g()), Math.min(m2.i(g0Var.g()) + i5, g0Var.h().length()));
    }

    public static final n1.d c(g0 g0Var, int i5) {
        return g0Var.e().subSequence(Math.max(0, m2.j(g0Var.g()) - i5), m2.j(g0Var.g()));
    }
}
