package g4;

import c4.n1;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r extends o3.d implements f4.d, o3.e {

    /* renamed from: p, reason: collision with root package name */
    public final f4.d f2354p;

    /* renamed from: q, reason: collision with root package name */
    public final m3.g f2355q;

    /* renamed from: r, reason: collision with root package name */
    public final int f2356r;

    /* renamed from: s, reason: collision with root package name */
    private m3.g f2357s;

    /* renamed from: t, reason: collision with root package name */
    private m3.d f2358t;

    public r(f4.d dVar, m3.g gVar) {
        super(n.f2348m, m3.h.f3540m);
        this.f2354p = dVar;
        this.f2355q = gVar;
        this.f2356r = ((Number) gVar.z(0, new u3.p() { // from class: g4.q
            @Override // u3.p
            public final Object f(Object obj, Object obj2) {
                return Integer.valueOf(r.y(((Integer) obj).intValue(), (g.b) obj2));
            }
        })).intValue();
    }

    private final void A(k kVar, Object obj) {
        throw new IllegalStateException(b4.e.f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + kVar.f2347n + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    private final void x(m3.g gVar, m3.g gVar2, Object obj) {
        if (gVar2 instanceof k) {
            A((k) gVar2, obj);
        }
        u.b(this, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int y(int i5, g.b bVar) {
        return i5 + 1;
    }

    private final Object z(m3.d dVar, Object obj) {
        m3.g gVarD = dVar.d();
        n1.g(gVarD);
        m3.g gVar = this.f2357s;
        if (gVar != gVarD) {
            x(gVarD, gVar, obj);
            this.f2357s = gVarD;
        }
        this.f2358t = dVar;
        u3.q qVar = s.f2359a;
        f4.d dVar2 = this.f2354p;
        v3.n.c(dVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        v3.n.c(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objE = qVar.e(dVar2, obj, this);
        if (!v3.n.a(objE, n3.b.e())) {
            this.f2358t = null;
        }
        return objE;
    }

    @Override // o3.d, m3.d
    public m3.g d() {
        m3.g gVar = this.f2357s;
        return gVar == null ? m3.h.f3540m : gVar;
    }

    @Override // o3.a, o3.e
    public o3.e g() {
        m3.d dVar = this.f2358t;
        if (dVar instanceof o3.e) {
            return (o3.e) dVar;
        }
        return null;
    }

    @Override // f4.d
    public Object l(Object obj, m3.d dVar) {
        try {
            Object objZ = z(dVar, obj);
            if (objZ == n3.b.e()) {
                o3.h.c(dVar);
            }
            return objZ == n3.b.e() ? objZ : i3.x.f2830a;
        } catch (Throwable th) {
            this.f2357s = new k(th, dVar.d());
            throw th;
        }
    }

    @Override // o3.a
    public StackTraceElement q() {
        return null;
    }

    @Override // o3.a
    protected Object r(Object obj) {
        Throwable thB = i3.p.b(obj);
        if (thB != null) {
            this.f2357s = new k(thB, d());
        }
        m3.d dVar = this.f2358t;
        if (dVar != null) {
            dVar.v(obj);
        }
        return n3.b.e();
    }

    @Override // o3.d, o3.a
    public void s() {
        super.s();
    }
}
