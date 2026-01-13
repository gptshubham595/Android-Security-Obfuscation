package c4;

import i3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class r0 {
    public static final void a(q0 q0Var, int i5) {
        m3.d dVarC = q0Var.c();
        boolean z4 = i5 == 4;
        if (z4 || !(dVarC instanceof h4.h) || b(i5) != b(q0Var.f1465o)) {
            d(q0Var, dVarC, z4);
            return;
        }
        h4.h hVar = (h4.h) dVarC;
        d0 d0Var = hVar.f2468p;
        m3.g gVarD = hVar.d();
        if (d0Var.u(gVarD)) {
            d0Var.l(gVarD, q0Var);
        } else {
            e(q0Var);
        }
    }

    public static final boolean b(int i5) {
        return i5 == 1 || i5 == 2;
    }

    public static final boolean c(int i5) {
        return i5 == 2;
    }

    public static final void d(q0 q0Var, m3.d dVar, boolean z4) {
        Object objF;
        Object objI = q0Var.i();
        Throwable thE = q0Var.e(objI);
        if (thE != null) {
            p.a aVar = i3.p.f2818m;
            objF = i3.q.a(thE);
        } else {
            p.a aVar2 = i3.p.f2818m;
            objF = q0Var.f(objI);
        }
        Object objA = i3.p.a(objF);
        if (!z4) {
            dVar.v(objA);
            return;
        }
        v3.n.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        h4.h hVar = (h4.h) dVar;
        m3.d dVar2 = hVar.f2469q;
        Object obj = hVar.f2471s;
        m3.g gVarD = dVar2.d();
        Object objI2 = h4.k0.i(gVarD, obj);
        h2 h2VarM = objI2 != h4.k0.f2483a ? b0.m(dVar2, gVarD, objI2) : null;
        try {
            hVar.f2469q.v(objA);
            i3.x xVar = i3.x.f2830a;
            if (h2VarM == null || h2VarM.P0()) {
                h4.k0.f(gVarD, objI2);
            }
        } catch (Throwable th) {
            if (h2VarM == null || h2VarM.P0()) {
                h4.k0.f(gVarD, objI2);
            }
            throw th;
        }
    }

    private static final void e(q0 q0Var) {
        w0 w0VarB = e2.f1426a.b();
        if (w0VarB.J()) {
            w0VarB.F(q0Var);
            return;
        }
        w0VarB.H(true);
        try {
            d(q0Var, q0Var.c(), true);
            do {
            } while (w0VarB.M());
        } finally {
            try {
            } finally {
            }
        }
    }
}
