package k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final String f3072a;

    /* renamed from: b, reason: collision with root package name */
    private final i3.e f3073b;

    public a(String str, i3.e eVar) {
        this.f3072a = str;
        this.f3073b = eVar;
    }

    public final i3.e a() {
        return this.f3073b;
    }

    public final String b() {
        return this.f3072a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return v3.n.a(this.f3072a, aVar.f3072a) && v3.n.a(this.f3073b, aVar.f3073b);
    }

    public int hashCode() {
        String str = this.f3072a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        i3.e eVar = this.f3073b;
        return iHashCode + (eVar != null ? eVar.hashCode() : 0);
    }

    public String toString() {
        return "AccessibilityAction(label=" + this.f3072a + ", action=" + this.f3073b + ')';
    }
}
