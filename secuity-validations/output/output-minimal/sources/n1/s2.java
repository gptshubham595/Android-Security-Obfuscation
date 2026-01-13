package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s2 extends q2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f3688a;

    public s2(String str) {
        super(null);
        this.f3688a = str;
    }

    public final String a() {
        return this.f3688a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s2) && v3.n.a(this.f3688a, ((s2) obj).f3688a);
    }

    public int hashCode() {
        return this.f3688a.hashCode();
    }

    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f3688a + ')';
    }
}
