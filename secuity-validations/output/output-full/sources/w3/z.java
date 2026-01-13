package w3;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class z extends d4.i {

    /* renamed from: f, reason: collision with root package name */
    public int f3733f;

    public z(int i4) {
        super(0L, false);
        this.f3733f = i4;
    }

    public abstract h3.d c();

    public Throwable d(Object obj) {
        m mVar = obj instanceof m ? (m) obj : null;
        if (mVar != null) {
            return mVar.f3690a;
        }
        return null;
    }

    public final void g(Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        u.g(c().j(), new d3.g("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            h3.d dVarC = c();
            p3.g.c(dVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            b4.f fVar = (b4.f) dVarC;
            j3.c cVar = fVar.f603h;
            Object obj = fVar.f605j;
            h3.i iVarJ = cVar.j();
            Object objL = b4.a.l(iVarJ, obj);
            n0 n0Var = null;
            g1 g1VarN = objL != b4.a.f592d ? u.n(cVar, iVarJ, objL) : null;
            try {
                h3.i iVarJ2 = cVar.j();
                Object objH = h();
                Throwable thD = d(objH);
                if (thD == null) {
                    int i4 = this.f3733f;
                    boolean z4 = true;
                    if (i4 != 1 && i4 != 2) {
                        z4 = false;
                    }
                    if (z4) {
                        n0Var = (n0) iVarJ2.c(q.f3700e);
                    }
                }
                if (n0Var != null && !n0Var.b()) {
                    CancellationException cancellationExceptionG = n0Var.g();
                    b(cancellationExceptionG);
                    cVar.n(r3.a.o(cancellationExceptionG));
                } else if (thD != null) {
                    cVar.n(r3.a.o(thD));
                } else {
                    cVar.n(f(objH));
                }
                if (g1VarN != null && !g1VarN.b0()) {
                    return;
                }
                b4.a.g(iVarJ, objL);
            } catch (Throwable th) {
                if (g1VarN == null || g1VarN.b0()) {
                    b4.a.g(iVarJ, objL);
                }
                throw th;
            }
        } catch (Throwable th2) {
            g(th2);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
