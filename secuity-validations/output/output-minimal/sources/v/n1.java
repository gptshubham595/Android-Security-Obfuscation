package v;

import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface n1 extends g.b {

    /* renamed from: l, reason: collision with root package name */
    public static final b f5395l = b.f5396m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public static Object a(n1 n1Var, Object obj, u3.p pVar) {
            return g.b.a.a(n1Var, obj, pVar);
        }

        public static g.b b(n1 n1Var, g.c cVar) {
            return g.b.a.b(n1Var, cVar);
        }

        public static m3.g c(n1 n1Var, g.c cVar) {
            return g.b.a.c(n1Var, cVar);
        }

        public static m3.g d(n1 n1Var, m3.g gVar) {
            return g.b.a.d(n1Var, gVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements g.c {

        /* renamed from: m, reason: collision with root package name */
        static final /* synthetic */ b f5396m = new b();

        private b() {
        }
    }

    @Override // m3.g.b
    default g.c getKey() {
        return f5395l;
    }

    Object y(u3.l lVar, m3.d dVar);
}
