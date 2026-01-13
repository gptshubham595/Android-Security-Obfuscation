package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h0 extends h {

    /* renamed from: e, reason: collision with root package name */
    public final h f1180e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f1181f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1182g;

    /* renamed from: h, reason: collision with root package name */
    public o3.c f1183h;

    /* renamed from: i, reason: collision with root package name */
    public final long f1184i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(h hVar, o3.c cVar, boolean z4, boolean z5) {
        o3.c cVarE;
        super(0L, m.f1197h);
        b.w wVar = p.f1207a;
        this.f1180e = hVar;
        this.f1181f = z4;
        this.f1182g = z5;
        this.f1183h = p.l(cVar, (hVar == null || (cVarE = hVar.e()) == null) ? p.f1216j.f1148e : cVarE, z4);
        this.f1184i = d0.k.b();
    }

    @Override // f0.h
    public final void c() {
        h hVar;
        this.f1178c = true;
        if (!this.f1182g || (hVar = this.f1180e) == null) {
            return;
        }
        hVar.c();
    }

    @Override // f0.h
    public final m d() {
        return v().d();
    }

    @Override // f0.h
    public final o3.c e() {
        return this.f1183h;
    }

    @Override // f0.h
    public final boolean f() {
        return v().f();
    }

    @Override // f0.h
    public final long g() {
        return v().g();
    }

    @Override // f0.h
    public final o3.c i() {
        return null;
    }

    @Override // f0.h
    public final void k() {
        v.j();
        throw null;
    }

    @Override // f0.h
    public final void l() {
        v.j();
        throw null;
    }

    @Override // f0.h
    public final void m() {
        v().m();
    }

    @Override // f0.h
    public final void n(c0 c0Var) {
        v().n(c0Var);
    }

    @Override // f0.h
    public final h u(o3.c cVar) {
        o3.c cVarL = p.l(cVar, this.f1183h, true);
        return !this.f1181f ? p.h(v().u(null), cVarL, true) : v().u(cVarL);
    }

    public final h v() {
        h hVar = this.f1180e;
        return hVar == null ? p.f1216j : hVar;
    }
}
