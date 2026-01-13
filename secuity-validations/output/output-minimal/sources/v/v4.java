package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v4 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5528a;

    public v4(Object obj) {
        this.f5528a = obj;
    }

    @Override // v.y4
    public Object a(n2 n2Var) {
        return this.f5528a;
    }

    public final Object b() {
        return this.f5528a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v4) && v3.n.a(this.f5528a, ((v4) obj).f5528a);
    }

    public int hashCode() {
        Object obj = this.f5528a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "StaticValueHolder(value=" + this.f5528a + ')';
    }
}
