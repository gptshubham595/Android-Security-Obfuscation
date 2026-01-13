package f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o0 extends d {

    /* renamed from: s, reason: collision with root package name */
    private final d f2086s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f2087t;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f2088u;

    /* renamed from: v, reason: collision with root package name */
    private u3.l f2089v;

    /* renamed from: w, reason: collision with root package name */
    private u3.l f2090w;

    /* renamed from: x, reason: collision with root package name */
    private final long f2091x;

    public o0(d dVar, u3.l lVar, u3.l lVar2, boolean z4, boolean z5) {
        u3.l lVarK;
        u3.l lVarG;
        super(v.f2117b, p.f2092q.a(), v.P(lVar, (dVar == null || (lVarG = dVar.g()) == null) ? v.f2126k.g() : lVarG, z4), v.S(lVar2, (dVar == null || (lVarK = dVar.k()) == null) ? v.f2126k.k() : lVarK));
        this.f2086s = dVar;
        this.f2087t = z4;
        this.f2088u = z5;
        this.f2089v = super.g();
        this.f2090w = super.k();
        this.f2091x = d0.t.a();
    }

    private final d U() {
        d dVar = this.f2086s;
        return dVar == null ? v.f2126k : dVar;
    }

    @Override // f0.d
    public m C() {
        return U().C();
    }

    @Override // f0.d
    public i.n0 E() {
        return U().E();
    }

    @Override // f0.d, f0.l
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public u3.l g() {
        return this.f2089v;
    }

    @Override // f0.d
    public void Q(i.n0 n0Var) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.d
    public d R(u3.l lVar, u3.l lVar2) {
        u3.l lVarQ = v.Q(lVar, g(), false, 4, null);
        u3.l lVarS = v.S(lVar2, k());
        return !this.f2087t ? new o0(U().R(null, lVarS), lVarQ, lVarS, false, true) : U().R(lVarQ, lVarS);
    }

    public final long V() {
        return this.f2091x;
    }

    @Override // f0.d, f0.l
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void m(l lVar) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.d, f0.l
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void n(l lVar) {
        c0.a();
        throw new i3.f();
    }

    public void Y(u3.l lVar) {
        this.f2089v = lVar;
    }

    public void Z(u3.l lVar) {
        this.f2090w = lVar;
    }

    @Override // f0.d, f0.l
    public void d() {
        d dVar;
        t(true);
        if (!this.f2088u || (dVar = this.f2086s) == null) {
            return;
        }
        dVar.d();
    }

    @Override // f0.l
    public p f() {
        return U().f();
    }

    @Override // f0.d, f0.l
    public boolean h() {
        return U().h();
    }

    @Override // f0.l
    public long i() {
        return U().i();
    }

    @Override // f0.d, f0.l
    public int j() {
        return U().j();
    }

    @Override // f0.d, f0.l
    public u3.l k() {
        return this.f2090w;
    }

    @Override // f0.d, f0.l
    public void o() {
        U().o();
    }

    @Override // f0.d, f0.l
    public void p(k0 k0Var) {
        U().p(k0Var);
    }

    @Override // f0.l
    public void u(p pVar) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.l
    public void v(long j5) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.d, f0.l
    public void w(int i5) {
        U().w(i5);
    }

    @Override // f0.d, f0.l
    public l x(u3.l lVar) {
        u3.l lVarQ = v.Q(lVar, g(), false, 4, null);
        return !this.f2087t ? v.I(U().x(null), lVarQ, true) : U().x(lVarQ);
    }
}
