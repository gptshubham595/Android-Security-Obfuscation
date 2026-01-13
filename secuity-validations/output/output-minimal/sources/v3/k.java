package v3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k extends d implements j, z3.d {

    /* renamed from: t, reason: collision with root package name */
    private final int f5618t;

    /* renamed from: u, reason: collision with root package name */
    private final int f5619u;

    public k(int i5, Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, (i6 & 1) == 1);
        this.f5618t = i5;
        this.f5619u = i6 >> 1;
    }

    @Override // v3.j
    public int b() {
        return this.f5618t;
    }

    @Override // v3.d
    protected z3.a d() {
        return a0.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return j().equals(kVar.j()) && n().equals(kVar.n()) && this.f5619u == kVar.f5619u && this.f5618t == kVar.f5618t && n.a(g(), kVar.g()) && n.a(k(), kVar.k());
        }
        if (obj instanceof z3.d) {
            return obj.equals(c());
        }
        return false;
    }

    public int hashCode() {
        return (((k() == null ? 0 : k().hashCode() * 31) + j().hashCode()) * 31) + n().hashCode();
    }

    public String toString() {
        z3.a aVarC = c();
        if (aVarC != this) {
            return aVarC.toString();
        }
        if ("<init>".equals(j())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + j() + " (Kotlin reflection is not available)";
    }
}
