package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5290a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f5291b;

    public h1(Object obj, Object obj2) {
        this.f5290a = obj;
        this.f5291b = obj2;
    }

    private final int a(Object obj) {
        if (obj instanceof Enum) {
            return ((Enum) obj).ordinal();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return v3.n.a(this.f5290a, h1Var.f5290a) && v3.n.a(this.f5291b, h1Var.f5291b);
    }

    public int hashCode() {
        return (a(this.f5290a) * 31) + a(this.f5291b);
    }

    public String toString() {
        return "JoinedKey(left=" + this.f5290a + ", right=" + this.f5291b + ')';
    }
}
