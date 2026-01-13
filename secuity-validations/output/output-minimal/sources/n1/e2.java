package n1;

import java.util.List;
import n1.c0;
import x1.e;
import x1.r;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e2 {

    /* renamed from: a, reason: collision with root package name */
    private static final e0.f f3595a = e0.i.e(new u3.p() { // from class: n1.y1
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return e2.i((e0.j) obj, (c0) obj2);
        }
    }, new u3.l() { // from class: n1.z1
        @Override // u3.l
        public final Object i(Object obj) {
            return e2.j(obj);
        }
    });

    /* renamed from: b, reason: collision with root package name */
    private static final e0.f f3596b = e0.i.e(new u3.p() { // from class: n1.a2
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return e2.g((e0.j) obj, (x1.e) obj2);
        }
    }, new u3.l() { // from class: n1.b2
        @Override // u3.l
        public final Object i(Object obj) {
            return e2.h(obj);
        }
    });

    /* renamed from: c, reason: collision with root package name */
    private static final e0.f f3597c = e0.i.e(new u3.p() { // from class: n1.c2
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return e2.k((e0.j) obj, (x1.r) obj2);
        }
    }, new u3.l() { // from class: n1.d2
        @Override // u3.l
        public final Object i(Object obj) {
            return e2.l(obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(e0.j jVar, x1.e eVar) {
        return Integer.valueOf(eVar.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x1.e h(Object obj) {
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.Int");
        return x1.e.c(x1.e.d(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(e0.j jVar, c0 c0Var) {
        return j3.q.g(x1.Z0(Boolean.valueOf(c0Var.b())), x1.Z0(h.d(c0Var.a())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 j(Object obj) {
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
        v3.n.b(bool);
        boolean zBooleanValue = bool.booleanValue();
        Object obj3 = list.get(1);
        h hVar = obj3 != null ? (h) obj3 : null;
        v3.n.b(hVar);
        return new c0(hVar.j(), zBooleanValue, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(e0.j jVar, x1.r rVar) {
        return j3.q.g(x1.Z0(r.b.d(rVar.b())), x1.Z0(Boolean.valueOf(rVar.c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x1.r l(Object obj) {
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        r.b bVar = obj2 != null ? (r.b) obj2 : null;
        v3.n.b(bVar);
        int iJ = bVar.j();
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        v3.n.b(bool);
        return new x1.r(iJ, bool.booleanValue(), null);
    }

    public static final e0.f m(c0.a aVar) {
        return f3595a;
    }

    public static final e0.f n(e.a aVar) {
        return f3596b;
    }

    public static final e0.f o(r.a aVar) {
        return f3597c;
    }
}
