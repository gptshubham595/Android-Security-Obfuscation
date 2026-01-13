package m3;

import m3.g;
import u3.l;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b implements g.c {

    /* renamed from: m, reason: collision with root package name */
    private final l f3532m;

    /* renamed from: n, reason: collision with root package name */
    private final g.c f3533n;

    public b(g.c cVar, l lVar) {
        n.e(cVar, "baseKey");
        n.e(lVar, "safeCast");
        this.f3532m = lVar;
        this.f3533n = cVar instanceof b ? ((b) cVar).f3533n : cVar;
    }

    public final boolean a(g.c cVar) {
        n.e(cVar, "key");
        return cVar == this || this.f3533n == cVar;
    }

    public final g.b b(g.b bVar) {
        n.e(bVar, "element");
        return (g.b) this.f3532m.i(bVar);
    }
}
