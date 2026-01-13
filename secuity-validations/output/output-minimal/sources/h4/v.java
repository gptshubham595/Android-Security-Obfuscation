package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v extends c4.d0 implements c4.n0 {

    /* renamed from: o, reason: collision with root package name */
    private final /* synthetic */ c4.n0 f2509o;

    /* renamed from: p, reason: collision with root package name */
    private final c4.d0 f2510p;

    /* renamed from: q, reason: collision with root package name */
    private final String f2511q;

    /* JADX WARN: Multi-variable type inference failed */
    public v(c4.d0 d0Var, String str) {
        c4.n0 n0Var = d0Var instanceof c4.n0 ? (c4.n0) d0Var : null;
        this.f2509o = n0Var == null ? c4.m0.a() : n0Var;
        this.f2510p = d0Var;
        this.f2511q = str;
    }

    @Override // c4.n0
    public void i(long j5, c4.k kVar) {
        this.f2509o.i(j5, kVar);
    }

    @Override // c4.d0
    public void l(m3.g gVar, Runnable runnable) {
        this.f2510p.l(gVar, runnable);
    }

    @Override // c4.d0
    public String toString() {
        return this.f2511q;
    }

    @Override // c4.d0
    public boolean u(m3.g gVar) {
        return this.f2510p.u(gVar);
    }
}
