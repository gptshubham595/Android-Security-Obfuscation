package f0;

import f0.m;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: s, reason: collision with root package name */
    private final d f2017s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2018t;

    public e(long j5, p pVar, u3.l lVar, u3.l lVar2, d dVar) {
        super(j5, pVar, lVar, lVar2);
        this.f2017s = dVar;
        dVar.m(this);
    }

    private final void U() {
        if (this.f2018t) {
            return;
        }
        this.f2018t = true;
        this.f2017s.n(this);
    }

    @Override // f0.d
    public m C() throws Throwable {
        e eVar;
        if (this.f2017s.D() || this.f2017s.e()) {
            return new m.a(this);
        }
        i.n0 n0VarE = E();
        long jI = i();
        Map mapY = n0VarE != null ? v.Y(this.f2017s.i(), this, this.f2017s.f()) : null;
        synchronized (v.O()) {
            try {
                v.o0(this);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (n0VarE == null || n0VarE.c() == 0) {
                    eVar = this;
                    b();
                    i3.x xVar = i3.x.f2830a;
                } else {
                    eVar = this;
                    m mVarJ = eVar.J(this.f2017s.i(), n0VarE, mapY, this.f2017s.f());
                    if (!v3.n.a(mVarJ, m.b.f2071a)) {
                        return mVarJ;
                    }
                    i.n0 n0VarE2 = eVar.f2017s.E();
                    if (n0VarE2 != null) {
                        n0VarE2.i(n0VarE);
                    } else {
                        eVar.f2017s.Q(n0VarE);
                        Q(null);
                    }
                }
                if (v3.n.g(eVar.f2017s.i(), jI) < 0) {
                    eVar.f2017s.B();
                }
                d dVar = eVar.f2017s;
                dVar.u(dVar.f().k(jI).j(F()));
                eVar.f2017s.K(jI);
                eVar.f2017s.M(y());
                eVar.f2017s.L(F());
                eVar.f2017s.N(G());
                i3.x xVar2 = i3.x.f2830a;
                P(true);
                U();
                g0.b.c(this, n0VarE);
                return m.b.f2071a;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // f0.d, f0.l
    public void d() {
        if (e()) {
            return;
        }
        super.d();
        U();
    }
}
