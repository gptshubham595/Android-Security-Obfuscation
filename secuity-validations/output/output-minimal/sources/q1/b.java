package q1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b implements x {

    /* renamed from: b, reason: collision with root package name */
    private final int f4264b;

    public b(int i5) {
        this.f4264b = i5;
    }

    @Override // q1.x
    public r d(r rVar) {
        int i5 = this.f4264b;
        return (i5 == 0 || i5 == Integer.MAX_VALUE) ? rVar : new r(y3.g.l(rVar.f() + this.f4264b, 1, 1000));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f4264b == ((b) obj).f4264b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f4264b);
    }

    public String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f4264b + ')';
    }
}
