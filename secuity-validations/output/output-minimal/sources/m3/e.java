package m3;

import m3.g;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface e extends g.b {

    /* renamed from: i, reason: collision with root package name */
    public static final b f3537i = b.f3538m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public static g.b a(e eVar, g.c cVar) {
            g.b bVarB;
            n.e(cVar, "key");
            if (!(cVar instanceof m3.b)) {
                if (e.f3537i != cVar) {
                    return null;
                }
                n.c(eVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return eVar;
            }
            m3.b bVar = (m3.b) cVar;
            if (!bVar.a(eVar.getKey()) || (bVarB = bVar.b(eVar)) == null) {
                return null;
            }
            return bVarB;
        }

        public static g b(e eVar, g.c cVar) {
            n.e(cVar, "key");
            if (!(cVar instanceof m3.b)) {
                return e.f3537i == cVar ? h.f3540m : eVar;
            }
            m3.b bVar = (m3.b) cVar;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.f3540m;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements g.c {

        /* renamed from: m, reason: collision with root package name */
        static final /* synthetic */ b f3538m = new b();

        private b() {
        }
    }

    d B(d dVar);

    void m(d dVar);
}
