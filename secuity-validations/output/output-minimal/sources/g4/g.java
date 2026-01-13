package g4;

import c4.b0;
import m3.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class g extends e {

    /* renamed from: p, reason: collision with root package name */
    protected final f4.c f2323p;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2324q;

        /* renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f2325r;

        a(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = g.this.new a(dVar);
            aVar.f2325r = obj;
            return aVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2324q;
            if (i5 == 0) {
                i3.q.b(obj);
                f4.d dVar = (f4.d) this.f2325r;
                g gVar = g.this;
                this.f2324q = 1;
                if (gVar.r(dVar, this) == objE) {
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
        public final Object f(f4.d dVar, m3.d dVar2) {
            return ((a) o(dVar, dVar2)).r(i3.x.f2830a);
        }
    }

    public g(f4.c cVar, m3.g gVar, int i5, e4.a aVar) {
        super(gVar, i5, aVar);
        this.f2323p = cVar;
    }

    static /* synthetic */ Object o(g gVar, f4.d dVar, m3.d dVar2) {
        if (gVar.f2314n == -3) {
            m3.g gVarD = dVar2.d();
            m3.g gVarK = b0.k(gVarD, gVar.f2313m);
            if (v3.n.a(gVarK, gVarD)) {
                Object objR = gVar.r(dVar, dVar2);
                return objR == n3.b.e() ? objR : i3.x.f2830a;
            }
            e.b bVar = m3.e.f3537i;
            if (v3.n.a(gVarK.a(bVar), gVarD.a(bVar))) {
                Object objQ = gVar.q(dVar, gVarK, dVar2);
                return objQ == n3.b.e() ? objQ : i3.x.f2830a;
            }
        }
        Object objA = super.a(dVar, dVar2);
        return objA == n3.b.e() ? objA : i3.x.f2830a;
    }

    static /* synthetic */ Object p(g gVar, e4.u uVar, m3.d dVar) {
        Object objR = gVar.r(new v(uVar), dVar);
        return objR == n3.b.e() ? objR : i3.x.f2830a;
    }

    private final Object q(f4.d dVar, m3.g gVar, m3.d dVar2) {
        return f.c(gVar, f.d(dVar, dVar2.d()), null, new a(null), dVar2, 4, null);
    }

    @Override // g4.e, f4.c
    public Object a(f4.d dVar, m3.d dVar2) {
        return o(this, dVar, dVar2);
    }

    @Override // g4.e
    protected Object f(e4.u uVar, m3.d dVar) {
        return p(this, uVar, dVar);
    }

    protected abstract Object r(f4.d dVar, m3.d dVar2);

    @Override // g4.e
    public String toString() {
        return this.f2323p + " -> " + super.toString();
    }
}
