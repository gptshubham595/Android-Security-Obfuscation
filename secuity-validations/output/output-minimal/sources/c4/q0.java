package c4;

import i3.p;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q0 extends j4.h {

    /* renamed from: o, reason: collision with root package name */
    public int f1465o;

    public q0(int i5) {
        this.f1465o = i5;
    }

    public abstract m3.d c();

    public Throwable e(Object obj) {
        v vVar = obj instanceof v ? (v) obj : null;
        if (vVar != null) {
            return vVar.f1500a;
        }
        return null;
    }

    public final void h(Throwable th) {
        f0.a(c().d(), new j0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            m3.d dVarC = c();
            v3.n.c(dVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            h4.h hVar = (h4.h) dVarC;
            m3.d dVar = hVar.f2469q;
            Object obj = hVar.f2471s;
            m3.g gVarD = dVar.d();
            Object objI = h4.k0.i(gVarD, obj);
            k1 k1Var = null;
            h2 h2VarM = objI != h4.k0.f2483a ? b0.m(dVar, gVarD, objI) : null;
            try {
                m3.g gVarD2 = dVar.d();
                Object objI2 = i();
                Throwable thE = e(objI2);
                if (thE == null && r0.b(this.f1465o)) {
                    k1Var = (k1) gVarD2.a(k1.f1445c);
                }
                if (k1Var != null && !k1Var.b()) {
                    CancellationException cancellationExceptionR = k1Var.r();
                    a(objI2, cancellationExceptionR);
                    p.a aVar = i3.p.f2818m;
                    dVar.v(i3.p.a(i3.q.a(cancellationExceptionR)));
                } else if (thE != null) {
                    p.a aVar2 = i3.p.f2818m;
                    dVar.v(i3.p.a(i3.q.a(thE)));
                } else {
                    p.a aVar3 = i3.p.f2818m;
                    dVar.v(i3.p.a(f(objI2)));
                }
                i3.x xVar = i3.x.f2830a;
                if (h2VarM != null && !h2VarM.P0()) {
                    return;
                }
                h4.k0.f(gVarD, objI);
            } catch (Throwable th) {
                if (h2VarM == null || h2VarM.P0()) {
                    h4.k0.f(gVarD, objI);
                }
                throw th;
            }
        } catch (Throwable th2) {
            h(th2);
        }
    }

    public Object f(Object obj) {
        return obj;
    }

    public void a(Object obj, Throwable th) {
    }
}
