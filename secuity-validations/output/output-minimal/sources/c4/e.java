package c4;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e extends a {

    /* renamed from: p, reason: collision with root package name */
    private final Thread f1421p;

    /* renamed from: q, reason: collision with root package name */
    private final w0 f1422q;

    public e(m3.g gVar, Thread thread, w0 w0Var) {
        super(gVar, true, true);
        this.f1421p = thread;
        this.f1422q = w0Var;
    }

    @Override // c4.q1
    protected void H(Object obj) {
        if (v3.n.a(Thread.currentThread(), this.f1421p)) {
            return;
        }
        Thread thread = this.f1421p;
        c.a();
        LockSupport.unpark(thread);
    }

    public final Object P0() throws Throwable {
        c.a();
        try {
            w0 w0Var = this.f1422q;
            if (w0Var != null) {
                w0.I(w0Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    w0 w0Var2 = this.f1422q;
                    long jL = w0Var2 != null ? w0Var2.L() : Long.MAX_VALUE;
                    if (k0()) {
                        w0 w0Var3 = this.f1422q;
                        if (w0Var3 != null) {
                            w0.D(w0Var3, false, 1, null);
                        }
                        c.a();
                        Object objH = r1.h(c0());
                        v vVar = objH instanceof v ? (v) objH : null;
                        if (vVar == null) {
                            return objH;
                        }
                        throw vVar.f1500a;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jL);
                } catch (Throwable th) {
                    w0 w0Var4 = this.f1422q;
                    if (w0Var4 != null) {
                        w0.D(w0Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            J(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            c.a();
            throw th2;
        }
    }

    @Override // c4.q1
    protected boolean l0() {
        return true;
    }
}
