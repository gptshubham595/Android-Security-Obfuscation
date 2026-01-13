package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class r extends p1 implements q {

    /* renamed from: q, reason: collision with root package name */
    public final s f1481q;

    public r(s sVar) {
        this.f1481q = sVar;
    }

    @Override // c4.q
    public boolean c(Throwable th) {
        return v().Q(th);
    }

    @Override // c4.q
    public k1 getParent() {
        return v();
    }

    @Override // c4.p1
    public boolean w() {
        return true;
    }

    @Override // c4.p1
    public void x(Throwable th) {
        this.f1481q.j(v());
    }
}
