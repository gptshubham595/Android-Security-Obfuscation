package b1;

import d1.g0;
import d1.q0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n {
    public static final q0 a(q0 q0Var) {
        g0 g0VarE1 = q0Var.e1();
        while (true) {
            g0 g0VarX0 = g0VarE1.x0();
            if ((g0VarX0 != null ? g0VarX0.i0() : null) == null) {
                q0 q0VarB2 = g0VarE1.t0().b2();
                v3.n.b(q0VarB2);
                return q0VarB2;
            }
            g0 g0VarX02 = g0VarE1.x0();
            g0 g0VarI0 = g0VarX02 != null ? g0VarX02.i0() : null;
            v3.n.b(g0VarI0);
            if (g0VarI0.V0()) {
                g0VarE1 = g0VarE1.x0();
                v3.n.b(g0VarE1);
            } else {
                g0 g0VarX03 = g0VarE1.x0();
                v3.n.b(g0VarX03);
                g0VarE1 = g0VarX03.i0();
                v3.n.b(g0VarE1);
            }
        }
    }
}
