package m3;

import m3.e;
import u3.p;
import v3.n;
import v3.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface g {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: m3.g$a$a, reason: collision with other inner class name */
        static final class C0069a extends o implements p {

            /* renamed from: n, reason: collision with root package name */
            public static final C0069a f3539n = new C0069a();

            C0069a() {
                super(2);
            }

            @Override // u3.p
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final g f(g gVar, b bVar) {
                n.e(gVar, "acc");
                n.e(bVar, "element");
                g gVarH = gVar.h(bVar.getKey());
                h hVar = h.f3540m;
                if (gVarH == hVar) {
                    return bVar;
                }
                e.b bVar2 = e.f3537i;
                e eVar = (e) gVarH.a(bVar2);
                if (eVar == null) {
                    return new m3.c(gVarH, bVar);
                }
                g gVarH2 = gVarH.h(bVar2);
                return gVarH2 == hVar ? new m3.c(bVar, eVar) : new m3.c(new m3.c(gVarH2, bVar), eVar);
            }
        }

        public static g a(g gVar, g gVar2) {
            n.e(gVar2, "context");
            return gVar2 == h.f3540m ? gVar : (g) gVar2.z(gVar, C0069a.f3539n);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface b extends g {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public static Object a(b bVar, Object obj, p pVar) {
                n.e(pVar, "operation");
                return pVar.f(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                n.e(cVar, "key");
                if (!n.a(bVar.getKey(), cVar)) {
                    return null;
                }
                n.c(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static g c(b bVar, c cVar) {
                n.e(cVar, "key");
                return n.a(bVar.getKey(), cVar) ? h.f3540m : bVar;
            }

            public static g d(b bVar, g gVar) {
                n.e(gVar, "context");
                return a.a(bVar, gVar);
            }
        }

        @Override // m3.g
        b a(c cVar);

        c getKey();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface c {
    }

    b a(c cVar);

    g h(c cVar);

    g t(g gVar);

    Object z(Object obj, p pVar);
}
