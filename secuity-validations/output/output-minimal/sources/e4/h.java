package e4;

import c4.l1;
import c4.q1;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h extends c4.a implements g {

    /* renamed from: p, reason: collision with root package name */
    private final g f1988p;

    public h(m3.g gVar, g gVar2, boolean z4, boolean z5) {
        super(gVar, z4, z5);
        this.f1988p = gVar2;
    }

    @Override // c4.q1
    public void M(Throwable th) {
        CancellationException cancellationExceptionE0 = q1.E0(this, th, null, 1, null);
        this.f1988p.c(cancellationExceptionE0);
        J(cancellationExceptionE0);
    }

    protected final g P0() {
        return this.f1988p;
    }

    @Override // c4.q1, c4.k1
    public final void c(CancellationException cancellationException) {
        if (j0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new l1(P(), null, this);
        }
        M(cancellationException);
    }

    @Override // e4.w
    public boolean i(Throwable th) {
        return this.f1988p.i(th);
    }

    @Override // e4.v
    public i iterator() {
        return this.f1988p.iterator();
    }

    @Override // e4.w
    public Object l(Object obj, m3.d dVar) {
        return this.f1988p.l(obj, dVar);
    }

    @Override // e4.w
    public Object u(Object obj) {
        return this.f1988p.u(obj);
    }
}
