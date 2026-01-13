package m3;

import m3.g;
import u3.p;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a implements g.b {

    /* renamed from: m, reason: collision with root package name */
    private final g.c f3531m;

    public a(g.c cVar) {
        n.e(cVar, "key");
        this.f3531m = cVar;
    }

    @Override // m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return g.b.a.b(this, cVar);
    }

    @Override // m3.g.b
    public g.c getKey() {
        return this.f3531m;
    }

    @Override // m3.g
    public g h(g.c cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // m3.g
    public g t(g gVar) {
        return g.b.a.d(this, gVar);
    }

    @Override // m3.g
    public Object z(Object obj, p pVar) {
        return g.b.a.a(this, obj, pVar);
    }
}
