package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y0 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    private final v1 f5572a;

    public y0(v1 v1Var) {
        this.f5572a = v1Var;
    }

    @Override // v.y4
    public Object a(n2 n2Var) {
        return this.f5572a.getValue();
    }

    public final v1 b() {
        return this.f5572a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y0) && v3.n.a(this.f5572a, ((y0) obj).f5572a);
    }

    public int hashCode() {
        return this.f5572a.hashCode();
    }

    public String toString() {
        return "DynamicValueHolder(state=" + this.f5572a + ')';
    }
}
