package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class f {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Object f2178m;

        public a(Object obj) {
            this.f2178m = obj;
        }

        @Override // f4.c
        public Object a(d dVar, m3.d dVar2) {
            Object objL = dVar.l(this.f2178m, dVar2);
            return objL == n3.b.e() ? objL : i3.x.f2830a;
        }
    }

    public static final c a(u3.p pVar) {
        return new u(pVar);
    }

    public static final c b(Object obj) {
        return new a(obj);
    }
}
