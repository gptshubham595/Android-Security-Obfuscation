package w3;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: g, reason: collision with root package name */
    public final Thread f3651g;

    /* renamed from: h, reason: collision with root package name */
    public final h0 f3652h;

    public c(h3.i iVar, Thread thread, h0 h0Var) {
        super(iVar, true);
        this.f3651g = thread;
        this.f3652h = h0Var;
    }

    @Override // w3.u0
    public final void u(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f3651g;
        if (p3.g.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
