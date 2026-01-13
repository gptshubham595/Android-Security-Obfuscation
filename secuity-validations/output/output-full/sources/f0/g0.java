package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g0 extends d {

    /* renamed from: o, reason: collision with root package name */
    public final d f1170o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f1171p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f1172q;

    /* renamed from: r, reason: collision with root package name */
    public o3.c f1173r;

    /* renamed from: s, reason: collision with root package name */
    public o3.c f1174s;

    /* renamed from: t, reason: collision with root package name */
    public final long f1175t;

    /* JADX WARN: Illegal instructions before constructor call */
    public g0(d dVar, o3.c cVar, o3.c cVar2, boolean z4, boolean z5) {
        o3.c cVarI;
        o3.c cVarE;
        b.w wVar = p.f1207a;
        super(0L, m.f1197h, p.l(cVar, (dVar == null || (cVarE = dVar.e()) == null) ? p.f1216j.f1148e : cVarE, z4), p.b(cVar2, (dVar == null || (cVarI = dVar.i()) == null) ? p.f1216j.f1149f : cVarI));
        this.f1170o = dVar;
        this.f1171p = z4;
        this.f1172q = z5;
        this.f1173r = this.f1148e;
        this.f1174s = this.f1149f;
        this.f1175t = d0.k.b();
    }

    @Override // f0.d
    public final void B(i.g0 g0Var) {
        v.j();
        throw null;
    }

    @Override // f0.d
    public final d C(o3.c cVar, o3.c cVar2) {
        o3.c cVarL = p.l(cVar, this.f1173r, true);
        o3.c cVarB = p.b(cVar2, this.f1174s);
        return !this.f1171p ? new g0(D().C(null, cVarB), cVarL, cVarB, false, true) : D().C(cVarL, cVarB);
    }

    public final d D() {
        d dVar = this.f1170o;
        return dVar == null ? p.f1216j : dVar;
    }

    @Override // f0.d, f0.h
    public final void c() {
        d dVar;
        this.f1178c = true;
        if (!this.f1172q || (dVar = this.f1170o) == null) {
            return;
        }
        dVar.c();
    }

    @Override // f0.h
    public final m d() {
        return D().d();
    }

    @Override // f0.d, f0.h
    public final o3.c e() {
        return this.f1173r;
    }

    @Override // f0.d, f0.h
    public final boolean f() {
        return D().f();
    }

    @Override // f0.h
    public final long g() {
        return D().g();
    }

    @Override // f0.d, f0.h
    public final int h() {
        return D().h();
    }

    @Override // f0.d, f0.h
    public final o3.c i() {
        return this.f1174s;
    }

    @Override // f0.d, f0.h
    public final void k() {
        v.j();
        throw null;
    }

    @Override // f0.d, f0.h
    public final void l() {
        v.j();
        throw null;
    }

    @Override // f0.d, f0.h
    public final void m() {
        D().m();
    }

    @Override // f0.d, f0.h
    public final void n(c0 c0Var) {
        D().n(c0Var);
    }

    @Override // f0.h
    public final void r(m mVar) {
        v.j();
        throw null;
    }

    @Override // f0.h
    public final void s(long j4) {
        v.j();
        throw null;
    }

    @Override // f0.d, f0.h
    public final void t(int i4) {
        D().t(i4);
    }

    @Override // f0.d, f0.h
    public final h u(o3.c cVar) {
        o3.c cVarL = p.l(cVar, this.f1173r, true);
        return !this.f1171p ? p.h(D().u(null), cVarL, true) : D().u(cVarL);
    }

    @Override // f0.d
    public final v w() {
        return D().w();
    }

    @Override // f0.d
    public final i.g0 x() {
        return D().x();
    }

    @Override // f0.d
    /* renamed from: y */
    public final o3.c e() {
        return this.f1173r;
    }
}
