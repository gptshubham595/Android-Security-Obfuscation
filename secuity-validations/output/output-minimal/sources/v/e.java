package v;

import i3.p;
import m3.g;
import v.n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e implements n1 {

    /* renamed from: m, reason: collision with root package name */
    private final u3.a f5188m;

    /* renamed from: o, reason: collision with root package name */
    private Throwable f5190o;

    /* renamed from: n, reason: collision with root package name */
    private final Object f5189n = new Object();

    /* renamed from: p, reason: collision with root package name */
    private final d0.a f5191p = a.b();

    /* renamed from: q, reason: collision with root package name */
    private i.j0 f5192q = new i.j0(0, 1, null);

    /* renamed from: r, reason: collision with root package name */
    private i.j0 f5193r = new i.j0(0, 1, null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private u3.l f5195a;

        /* renamed from: b, reason: collision with root package name */
        private c4.k f5196b;

        public b(u3.l lVar, c4.k kVar) {
            this.f5195a = lVar;
            this.f5196b = kVar;
        }

        public final void a() {
            this.f5195a = null;
            this.f5196b = null;
        }

        public final void b(long j5) {
            c4.k kVar;
            Object objA;
            u3.l lVar = this.f5195a;
            if (lVar == null || (kVar = this.f5196b) == null) {
                return;
            }
            try {
                p.a aVar = i3.p.f2818m;
                objA = i3.p.a(lVar.i(Long.valueOf(j5)));
            } catch (Throwable th) {
                p.a aVar2 = i3.p.f2818m;
                objA = i3.p.a(i3.q.a(th));
            }
            kVar.v(objA);
        }

        public final void c(Throwable th) {
            c4.k kVar = this.f5196b;
            if (kVar != null) {
                p.a aVar = i3.p.f2818m;
                kVar.v(i3.p.a(i3.q.a(th)));
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c implements u3.l {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ b f5197m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ e f5198n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ v3.y f5199o;

        c(b bVar, e eVar, v3.y yVar) {
            this.f5197m = bVar;
            this.f5198n = eVar;
            this.f5199o = yVar;
        }

        public final void c(Throwable th) {
            int i5;
            this.f5197m.a();
            d0.a aVar = this.f5198n.f5191p;
            int i6 = this.f5199o.f5626m;
            do {
                i5 = aVar.get();
            } while (!aVar.compareAndSet(i5, ((i5 >>> 27) & 15) == i6 ? i5 - 1 : i5));
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((Throwable) obj);
            return i3.x.f2830a;
        }
    }

    public e(u3.a aVar) {
        this.f5188m = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(Throwable th) {
        int i5;
        synchronized (this.f5189n) {
            try {
                if (this.f5190o != null) {
                    return;
                }
                this.f5190o = th;
                i.j0 j0Var = this.f5192q;
                Object[] objArr = j0Var.f2643a;
                int i6 = j0Var.f2644b;
                for (int i7 = 0; i7 < i6; i7++) {
                    ((b) objArr[i7]).c(th);
                }
                this.f5192q.n();
                d0.a aVar = this.f5191p;
                do {
                    i5 = aVar.get();
                } while (!aVar.compareAndSet(i5, a.d(aVar, ((i5 >>> 27) & 15) + 1, 0)));
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean C() {
        return (this.f5191p.get() & 134217727) > 0;
    }

    public final void D(long j5) {
        int i5;
        int i6;
        synchronized (this.f5189n) {
            try {
                i.j0 j0Var = this.f5192q;
                this.f5192q = this.f5193r;
                this.f5193r = j0Var;
                d0.a aVar = this.f5191p;
                do {
                    i5 = aVar.get();
                } while (!aVar.compareAndSet(i5, a.d(aVar, ((i5 >>> 27) & 15) + 1, 0)));
                int iD = j0Var.d();
                for (i6 = 0; i6 < iD; i6++) {
                    ((b) j0Var.c(i6)).b(j5);
                }
                j0Var.n();
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return n1.a.b(this, cVar);
    }

    @Override // m3.g
    public m3.g h(g.c cVar) {
        return n1.a.c(this, cVar);
    }

    @Override // m3.g
    public m3.g t(m3.g gVar) {
        return n1.a.d(this, gVar);
    }

    @Override // v.n1
    public Object y(u3.l lVar, m3.d dVar) {
        int i5;
        int i6;
        boolean z4 = true;
        c4.l lVar2 = new c4.l(n3.b.c(dVar), 1);
        lVar2.B();
        b bVar = new b(lVar, lVar2);
        v3.y yVar = new v3.y();
        yVar.f5626m = -1;
        synchronized (this.f5189n) {
            Throwable th = this.f5190o;
            if (th != null) {
                p.a aVar = i3.p.f2818m;
                lVar2.v(i3.p.a(i3.q.a(th)));
            } else {
                d0.a aVar2 = this.f5191p;
                do {
                    i5 = aVar2.get();
                    i6 = i5 + 1;
                } while (!aVar2.compareAndSet(i5, i6));
                if ((134217727 & i6) != 1) {
                    z4 = false;
                }
                yVar.f5626m = (i6 >>> 27) & 15;
                this.f5192q.k(bVar);
                lVar2.G(new c(bVar, this, yVar));
                if (z4 && this.f5188m != null) {
                    try {
                        this.f5188m.a();
                    } catch (Throwable th2) {
                        w(th2);
                    }
                }
            }
        }
        Object objT = lVar2.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT;
    }

    @Override // m3.g
    public Object z(Object obj, u3.p pVar) {
        return n1.a.a(this, obj, pVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0088a f5194a = new C0088a(null);

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: v.e$a$a, reason: collision with other inner class name */
        public static final class C0088a {
            public /* synthetic */ C0088a(v3.h hVar) {
                this();
            }

            private C0088a() {
            }
        }

        public static d0.a b() {
            return c(new d0.a(0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int d(d0.a aVar, int i5, int i6) {
            return ((i5 & 15) << 27) | (134217727 & i6);
        }

        private static d0.a c(d0.a aVar) {
            return aVar;
        }
    }
}
