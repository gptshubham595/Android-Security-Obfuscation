package f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p0 extends l {

    /* renamed from: g, reason: collision with root package name */
    private final l f2104g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f2105h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f2106i;

    /* renamed from: j, reason: collision with root package name */
    private u3.l f2107j;

    /* renamed from: k, reason: collision with root package name */
    private final u3.l f2108k;

    /* renamed from: l, reason: collision with root package name */
    private final long f2109l;

    /* renamed from: m, reason: collision with root package name */
    private final l f2110m;

    public p0(l lVar, u3.l lVar2, boolean z4, boolean z5) {
        u3.l lVarG;
        super(v.f2117b, p.f2092q.a(), null);
        this.f2104g = lVar;
        this.f2105h = z4;
        this.f2106i = z5;
        this.f2107j = v.P(lVar2, (lVar == null || (lVarG = lVar.g()) == null) ? v.f2126k.g() : lVarG, z4);
        this.f2109l = d0.t.a();
        this.f2110m = this;
    }

    private final l A() {
        l lVar = this.f2104g;
        return lVar == null ? v.f2126k : lVar;
    }

    @Override // f0.l
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public u3.l g() {
        return this.f2107j;
    }

    public final long C() {
        return this.f2109l;
    }

    @Override // f0.l
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void m(l lVar) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.l
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void n(l lVar) {
        c0.a();
        throw new i3.f();
    }

    public void F(u3.l lVar) {
        this.f2107j = lVar;
    }

    @Override // f0.l
    public void d() {
        l lVar;
        t(true);
        if (!this.f2106i || (lVar = this.f2104g) == null) {
            return;
        }
        lVar.d();
    }

    @Override // f0.l
    public p f() {
        return A().f();
    }

    @Override // f0.l
    public boolean h() {
        return A().h();
    }

    @Override // f0.l
    public long i() {
        return A().i();
    }

    @Override // f0.l
    public u3.l k() {
        return this.f2108k;
    }

    @Override // f0.l
    public void o() {
        A().o();
    }

    @Override // f0.l
    public void p(k0 k0Var) {
        A().p(k0Var);
    }

    @Override // f0.l
    public l x(u3.l lVar) {
        u3.l lVarQ = v.Q(lVar, g(), false, 4, null);
        return !this.f2105h ? v.I(A().x(null), lVarQ, true) : A().x(lVarQ);
    }
}
