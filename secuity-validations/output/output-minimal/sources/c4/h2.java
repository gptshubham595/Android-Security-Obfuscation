package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h2 extends h4.z {

    /* renamed from: q, reason: collision with root package name */
    private final ThreadLocal f1432q;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public h2(m3.g gVar, m3.d dVar) {
        i2 i2Var = i2.f1442m;
        super(gVar.a(i2Var) == null ? gVar.t(i2Var) : gVar, dVar);
        this.f1432q = new ThreadLocal();
        if (dVar.d().a(m3.e.f3537i) instanceof d0) {
            return;
        }
        Object objI = h4.k0.i(gVar, null);
        h4.k0.f(gVar, objI);
        Q0(gVar, objI);
    }

    @Override // h4.z, c4.a
    protected void L0(Object obj) {
        if (this.threadLocalIsSet) {
            i3.n nVar = (i3.n) this.f1432q.get();
            if (nVar != null) {
                h4.k0.f((m3.g) nVar.a(), nVar.b());
            }
            this.f1432q.remove();
        }
        Object objA = x.a(obj, this.f2513p);
        m3.d dVar = this.f2513p;
        m3.g gVarD = dVar.d();
        Object objI = h4.k0.i(gVarD, null);
        h2 h2VarM = objI != h4.k0.f2483a ? b0.m(dVar, gVarD, objI) : null;
        try {
            this.f2513p.v(objA);
            i3.x xVar = i3.x.f2830a;
            if (h2VarM == null || h2VarM.P0()) {
                h4.k0.f(gVarD, objI);
            }
        } catch (Throwable th) {
            if (h2VarM == null || h2VarM.P0()) {
                h4.k0.f(gVarD, objI);
            }
            throw th;
        }
    }

    public final boolean P0() {
        boolean z4 = this.threadLocalIsSet && this.f1432q.get() == null;
        this.f1432q.remove();
        return !z4;
    }

    public final void Q0(m3.g gVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f1432q.set(i3.t.a(gVar, obj));
    }
}
