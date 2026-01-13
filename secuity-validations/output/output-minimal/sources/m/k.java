package m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class k implements m {

    /* renamed from: a, reason: collision with root package name */
    private final q f3475a;

    /* renamed from: b, reason: collision with root package name */
    private final y1.d f3476b;

    public k(q qVar, y1.d dVar) {
        this.f3475a = qVar;
        this.f3476b = dVar;
    }

    @Override // m.m
    public float a(y1.s sVar) {
        y1.d dVar = this.f3476b;
        return dVar.K0(this.f3475a.d(dVar, sVar));
    }

    @Override // m.m
    public float b() {
        y1.d dVar = this.f3476b;
        return dVar.K0(this.f3475a.b(dVar));
    }

    @Override // m.m
    public float c() {
        y1.d dVar = this.f3476b;
        return dVar.K0(this.f3475a.c(dVar));
    }

    @Override // m.m
    public float d(y1.s sVar) {
        y1.d dVar = this.f3476b;
        return dVar.K0(this.f3475a.a(dVar, sVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return v3.n.a(this.f3475a, kVar.f3475a) && v3.n.a(this.f3476b, kVar.f3476b);
    }

    public int hashCode() {
        return (this.f3475a.hashCode() * 31) + this.f3476b.hashCode();
    }

    public String toString() {
        return "InsetsPaddingValues(insets=" + this.f3475a + ", density=" + this.f3476b + ')';
    }
}
