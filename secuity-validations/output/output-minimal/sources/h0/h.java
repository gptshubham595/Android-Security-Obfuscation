package h0;

import java.util.List;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h implements f, w.f, g.b {

    /* renamed from: n, reason: collision with root package name */
    public static final a f2390n = new a(null);

    /* renamed from: o, reason: collision with root package name */
    public static final int f2391o = 8;

    /* renamed from: m, reason: collision with root package name */
    private final v.r f2392m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements g.c {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public String toString() {
            return "CompositionErrorContext";
        }

        private a() {
        }
    }

    public h(v.r rVar) {
        this.f2392m = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(h hVar, Object obj) {
        return hVar.f2392m.s1(obj);
    }

    @Override // m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return g.b.a.b(this, cVar);
    }

    @Override // h0.f
    public boolean d(Throwable th, final Object obj) {
        return d.c(th, new u3.a() { // from class: h0.g
            @Override // u3.a
            public final Object a() {
                return h.l(this.f2388m, obj);
            }
        });
    }

    @Override // w.f
    public List g(Integer num) {
        return this.f2392m.Y0();
    }

    @Override // m3.g.b
    public g.c getKey() {
        return f2390n;
    }

    @Override // m3.g
    public m3.g h(g.c cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // m3.g
    public m3.g t(m3.g gVar) {
        return g.b.a.d(this, gVar);
    }

    @Override // m3.g
    public Object z(Object obj, u3.p pVar) {
        return g.b.a.a(this, obj, pVar);
    }
}
