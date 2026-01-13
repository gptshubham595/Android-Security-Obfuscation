package f4;

import i3.p;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i0 extends g4.d {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f2197a = new AtomicReference(null);

    @Override // g4.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(g0 g0Var) {
        if (h4.c.a(this.f2197a) != null) {
            return false;
        }
        h4.c.b(this.f2197a, h0.f2195a);
        return true;
    }

    public final Object e(m3.d dVar) {
        c4.l lVar = new c4.l(n3.b.c(dVar), 1);
        lVar.B();
        if (!v.a0.a(this.f2197a, h0.f2195a, lVar)) {
            p.a aVar = i3.p.f2818m;
            lVar.v(i3.p.a(i3.x.f2830a));
        }
        Object objT = lVar.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT == n3.b.e() ? objT : i3.x.f2830a;
    }

    @Override // g4.d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public m3.d[] b(g0 g0Var) {
        h4.c.b(this.f2197a, null);
        return g4.c.f2312a;
    }

    public final void g() {
        AtomicReference atomicReference = this.f2197a;
        while (true) {
            Object objA = h4.c.a(atomicReference);
            if (objA == null || objA == h0.f2196b) {
                return;
            }
            if (objA == h0.f2195a) {
                if (v.a0.a(this.f2197a, objA, h0.f2196b)) {
                    return;
                }
            } else if (v.a0.a(this.f2197a, objA, h0.f2195a)) {
                p.a aVar = i3.p.f2818m;
                ((c4.l) objA).v(i3.p.a(i3.x.f2830a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.f2197a.getAndSet(h0.f2195a);
        v3.n.b(andSet);
        return andSet == h0.f2196b;
    }
}
