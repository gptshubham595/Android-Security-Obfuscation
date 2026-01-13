package i0;

import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface m extends g.b {

    /* renamed from: g, reason: collision with root package name */
    public static final b f2765g = b.f2766m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public static Object a(m mVar, Object obj, u3.p pVar) {
            return g.b.a.a(mVar, obj, pVar);
        }

        public static g.b b(m mVar, g.c cVar) {
            return g.b.a.b(mVar, cVar);
        }

        public static m3.g c(m mVar, g.c cVar) {
            return g.b.a.c(mVar, cVar);
        }

        public static m3.g d(m mVar, m3.g gVar) {
            return g.b.a.d(mVar, gVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements g.c {

        /* renamed from: m, reason: collision with root package name */
        static final /* synthetic */ b f2766m = new b();

        private b() {
        }
    }

    @Override // m3.g.b
    default g.c getKey() {
        return f2765g;
    }
}
