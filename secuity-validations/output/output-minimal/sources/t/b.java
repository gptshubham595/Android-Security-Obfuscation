package t;

import m.q;
import v.n4;
import v.v1;
import y1.d;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b implements q {

    /* renamed from: b, reason: collision with root package name */
    private final v1 f4884b;

    public b(q qVar) {
        this.f4884b = n4.c(qVar, null, 2, null);
    }

    @Override // m.q
    public int a(d dVar, s sVar) {
        return e().a(dVar, sVar);
    }

    @Override // m.q
    public int b(d dVar) {
        return e().b(dVar);
    }

    @Override // m.q
    public int c(d dVar) {
        return e().c(dVar);
    }

    @Override // m.q
    public int d(d dVar, s sVar) {
        return e().d(dVar, sVar);
    }

    public final q e() {
        return (q) this.f4884b.getValue();
    }

    public final void f(q qVar) {
        this.f4884b.setValue(qVar);
    }
}
