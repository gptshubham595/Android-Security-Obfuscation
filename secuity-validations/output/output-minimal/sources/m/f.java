package m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class f implements c1.d {

    /* renamed from: b, reason: collision with root package name */
    private final u3.l f3459b;

    /* renamed from: c, reason: collision with root package name */
    private q f3460c;

    public f(u3.l lVar) {
        this.f3459b = lVar;
    }

    @Override // c1.d
    public void d(c1.j jVar) {
        q qVar = (q) jVar.d(t.a());
        if (v3.n.a(qVar, this.f3460c)) {
            return;
        }
        this.f3460c = qVar;
        this.f3459b.i(qVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && ((f) obj).f3459b == this.f3459b;
    }

    public int hashCode() {
        return this.f3459b.hashCode();
    }
}
