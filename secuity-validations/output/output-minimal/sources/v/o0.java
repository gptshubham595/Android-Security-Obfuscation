package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o0 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    private final u3.l f5400a;

    public o0(u3.l lVar) {
        this.f5400a = lVar;
    }

    @Override // v.y4
    public Object a(n2 n2Var) {
        return this.f5400a.i(n2Var);
    }

    public final u3.l b() {
        return this.f5400a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0) && v3.n.a(this.f5400a, ((o0) obj).f5400a);
    }

    public int hashCode() {
        return this.f5400a.hashCode();
    }

    public String toString() {
        return "ComputedValueHolder(compute=" + this.f5400a + ')';
    }
}
