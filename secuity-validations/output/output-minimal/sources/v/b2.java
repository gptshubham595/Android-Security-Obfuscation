package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f5172a;

    public b2(String str) {
        this.f5172a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b2) && v3.n.a(this.f5172a, ((b2) obj).f5172a);
    }

    public int hashCode() {
        return this.f5172a.hashCode();
    }

    public String toString() {
        return "OpaqueKey(key=" + this.f5172a + ')';
    }
}
