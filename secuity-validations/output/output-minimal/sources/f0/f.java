package f0;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f extends l {

    /* renamed from: g, reason: collision with root package name */
    private final u3.l f2020g;

    /* renamed from: h, reason: collision with root package name */
    private final l f2021h;

    public f(long j5, p pVar, u3.l lVar, l lVar2) {
        super(j5, pVar, null);
        this.f2020g = lVar;
        this.f2021h = lVar2;
        lVar2.m(this);
    }

    public final l A() {
        return this.f2021h;
    }

    @Override // f0.l
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public u3.l g() {
        return this.f2020g;
    }

    @Override // f0.l
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public Void m(l lVar) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.l
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void n(l lVar) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.l
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void p(k0 k0Var) {
        v.g0();
        throw new i3.f();
    }

    @Override // f0.l
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public f x(u3.l lVar) {
        Map map;
        y.e eVar = g0.b.f2283a;
        if (eVar != null) {
            i3.n nVarE = g0.b.e(eVar, this, true, lVar, null);
            g0.a aVar = (g0.a) nVarE.c();
            u3.l lVarA = aVar.a();
            aVar.b();
            map = (Map) nVarE.d();
            lVar = lVarA;
        } else {
            map = null;
        }
        f fVar = new f(i(), f(), v.Q(lVar, g(), false, 4, null), A());
        if (eVar != null) {
            g0.b.b(eVar, this, fVar, map);
        }
        return fVar;
    }

    @Override // f0.l
    public void d() {
        if (e()) {
            return;
        }
        if (i() != this.f2021h.i()) {
            b();
        }
        this.f2021h.n(this);
        super.d();
        g0.b.d(this);
    }

    @Override // f0.l
    public boolean h() {
        return true;
    }

    @Override // f0.l
    public u3.l k() {
        return null;
    }

    @Override // f0.l
    public void o() {
    }
}
