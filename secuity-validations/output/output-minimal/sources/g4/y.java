package g4;

import h4.k0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class y implements f4.d {

    /* renamed from: m, reason: collision with root package name */
    private final m3.g f2365m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f2366n;

    /* renamed from: o, reason: collision with root package name */
    private final u3.p f2367o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2368q;

        /* renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f2369r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ f4.d f2370s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f4.d dVar, m3.d dVar2) {
            super(2, dVar2);
            this.f2370s = dVar;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = new a(this.f2370s, dVar);
            aVar.f2369r = obj;
            return aVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2368q;
            if (i5 == 0) {
                i3.q.b(obj);
                Object obj2 = this.f2369r;
                f4.d dVar = this.f2370s;
                this.f2368q = 1;
                if (dVar.l(obj2, this) == objE) {
                    return objE;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3.q.b(obj);
            }
            return i3.x.f2830a;
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(Object obj, m3.d dVar) {
            return ((a) o(obj, dVar)).r(i3.x.f2830a);
        }
    }

    public y(f4.d dVar, m3.g gVar) {
        this.f2365m = gVar;
        this.f2366n = k0.g(gVar);
        this.f2367o = new a(dVar, null);
    }

    @Override // f4.d
    public Object l(Object obj, m3.d dVar) {
        Object objB = f.b(this.f2365m, obj, this.f2366n, this.f2367o, dVar);
        return objB == n3.b.e() ? objB : i3.x.f2830a;
    }
}
