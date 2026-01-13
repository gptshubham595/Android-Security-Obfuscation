package m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class h implements q {

    /* renamed from: b, reason: collision with root package name */
    private final q f3465b;

    /* renamed from: c, reason: collision with root package name */
    private final q f3466c;

    public h(q qVar, q qVar2) {
        this.f3465b = qVar;
        this.f3466c = qVar2;
    }

    @Override // m.q
    public int a(y1.d dVar, y1.s sVar) {
        return y3.g.e(this.f3465b.a(dVar, sVar) - this.f3466c.a(dVar, sVar), 0);
    }

    @Override // m.q
    public int b(y1.d dVar) {
        return y3.g.e(this.f3465b.b(dVar) - this.f3466c.b(dVar), 0);
    }

    @Override // m.q
    public int c(y1.d dVar) {
        return y3.g.e(this.f3465b.c(dVar) - this.f3466c.c(dVar), 0);
    }

    @Override // m.q
    public int d(y1.d dVar, y1.s sVar) {
        return y3.g.e(this.f3465b.d(dVar, sVar) - this.f3466c.d(dVar, sVar), 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return v3.n.a(hVar.f3465b, this.f3465b) && v3.n.a(hVar.f3466c, this.f3466c);
    }

    public int hashCode() {
        return (this.f3465b.hashCode() * 31) + this.f3466c.hashCode();
    }

    public String toString() {
        return '(' + this.f3465b + " - " + this.f3466c + ')';
    }
}
