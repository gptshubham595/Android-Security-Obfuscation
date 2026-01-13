package v3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s implements e {

    /* renamed from: a, reason: collision with root package name */
    private final Class f5621a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5622b;

    public s(Class cls, String str) {
        n.e(cls, "jClass");
        n.e(str, "moduleName");
        this.f5621a = cls;
        this.f5622b = str;
    }

    @Override // v3.e
    public Class c() {
        return this.f5621a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof s) && n.a(c(), ((s) obj).c());
    }

    public int hashCode() {
        return c().hashCode();
    }

    public String toString() {
        return c().toString() + " (Kotlin reflection is not available)";
    }
}
