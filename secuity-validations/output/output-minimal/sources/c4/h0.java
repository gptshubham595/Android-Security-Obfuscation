package c4;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h0 {
    public static final g0 a(m3.g gVar) {
        if (gVar.a(k1.f1445c) == null) {
            gVar = gVar.t(o1.b(null, 1, null));
        }
        return new h4.d(gVar);
    }

    public static final g0 b() {
        return new h4.d(c2.b(null, 1, null).t(s0.c()));
    }

    public static final void c(g0 g0Var, CancellationException cancellationException) {
        k1 k1Var = (k1) g0Var.getCoroutineContext().a(k1.f1445c);
        if (k1Var != null) {
            k1Var.c(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + g0Var).toString());
    }

    public static final Object d(u3.p pVar, m3.d dVar) {
        h4.z zVar = new h4.z(dVar.d(), dVar);
        Object objB = i4.b.b(zVar, zVar, pVar);
        if (objB == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objB;
    }

    public static final g0 e(g0 g0Var, m3.g gVar) {
        return new h4.d(g0Var.getCoroutineContext().t(gVar));
    }
}
