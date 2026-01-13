package f0;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i extends l {

    /* renamed from: g, reason: collision with root package name */
    private final u3.l f2052g;

    /* renamed from: h, reason: collision with root package name */
    private int f2053h;

    public i(long j5, p pVar, u3.l lVar) {
        super(j5, pVar, null);
        this.f2052g = lVar;
        this.f2053h = 1;
    }

    @Override // f0.l
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public u3.l g() {
        return this.f2052g;
    }

    @Override // f0.l
    public void d() {
        if (e()) {
            return;
        }
        n(this);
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
    public void m(l lVar) {
        this.f2053h++;
    }

    @Override // f0.l
    public void n(l lVar) {
        int i5 = this.f2053h - 1;
        this.f2053h = i5;
        if (i5 == 0) {
            b();
        }
    }

    @Override // f0.l
    public void p(k0 k0Var) {
        v.g0();
        throw new i3.f();
    }

    @Override // f0.l
    public l x(u3.l lVar) {
        Map map;
        v.o0(this);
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
        f fVar = new f(i(), f(), v.Q(lVar, g(), false, 4, null), this);
        if (eVar != null) {
            g0.b.b(eVar, this, fVar, map);
        }
        return fVar;
    }

    @Override // f0.l
    public void o() {
    }
}
