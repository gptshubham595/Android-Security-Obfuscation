package c4;

import c4.x0;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class y0 extends w0 {
    protected abstract Thread O();

    protected void P(long j5, x0.b bVar) {
        l0.f1454u.e0(j5, bVar);
    }

    protected final void Q() {
        Thread threadO = O();
        if (Thread.currentThread() != threadO) {
            c.a();
            LockSupport.unpark(threadO);
        }
    }
}
