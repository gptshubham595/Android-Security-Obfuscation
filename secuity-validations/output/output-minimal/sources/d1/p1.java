package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class p1 implements l1 {

    /* renamed from: m, reason: collision with root package name */
    private b1.q f1769m;

    /* renamed from: n, reason: collision with root package name */
    private final p0 f1770n;

    public p1(b1.q qVar, p0 p0Var) {
        this.f1769m = qVar;
        this.f1770n = p0Var;
    }

    @Override // d1.l1
    public boolean T() {
        return this.f1770n.s().w();
    }

    public final p0 a() {
        return this.f1770n;
    }

    public final b1.q b() {
        return this.f1769m;
    }

    public final void c(b1.q qVar) {
        this.f1769m = qVar;
    }
}
