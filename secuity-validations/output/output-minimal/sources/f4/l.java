package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class l {

    /* renamed from: a, reason: collision with root package name */
    private static final u3.l f2198a = new u3.l() { // from class: f4.j
        @Override // u3.l
        public final Object i(Object obj) {
            return l.d(obj);
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private static final u3.p f2199b = new u3.p() { // from class: f4.k
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return Boolean.valueOf(l.c(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(Object obj, Object obj2) {
        return v3.n.a(obj, obj2);
    }

    public static final c e(c cVar) {
        return cVar instanceof f0 ? cVar : f(cVar, f2198a, f2199b);
    }

    private static final c f(c cVar, u3.l lVar, u3.p pVar) {
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            if (bVar.f2150n == lVar && bVar.f2151o == pVar) {
                return cVar;
            }
        }
        return new b(cVar, lVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }
}
