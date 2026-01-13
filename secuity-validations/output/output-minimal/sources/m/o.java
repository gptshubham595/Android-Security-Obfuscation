package m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class o implements q {

    /* renamed from: b, reason: collision with root package name */
    private final q f3485b;

    /* renamed from: c, reason: collision with root package name */
    private final q f3486c;

    public o(q qVar, q qVar2) {
        this.f3485b = qVar;
        this.f3486c = qVar2;
    }

    @Override // m.q
    public int a(y1.d dVar, y1.s sVar) {
        return Math.max(this.f3485b.a(dVar, sVar), this.f3486c.a(dVar, sVar));
    }

    @Override // m.q
    public int b(y1.d dVar) {
        return Math.max(this.f3485b.b(dVar), this.f3486c.b(dVar));
    }

    @Override // m.q
    public int c(y1.d dVar) {
        return Math.max(this.f3485b.c(dVar), this.f3486c.c(dVar));
    }

    @Override // m.q
    public int d(y1.d dVar, y1.s sVar) {
        return Math.max(this.f3485b.d(dVar, sVar), this.f3486c.d(dVar, sVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return v3.n.a(oVar.f3485b, this.f3485b) && v3.n.a(oVar.f3486c, this.f3486c);
    }

    public int hashCode() {
        return this.f3485b.hashCode() + (this.f3486c.hashCode() * 31);
    }

    public String toString() {
        return '(' + this.f3485b + " ∪ " + this.f3486c + ')';
    }
}
