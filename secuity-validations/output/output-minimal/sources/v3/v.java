package v3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v extends d implements z3.h {

    /* renamed from: t, reason: collision with root package name */
    private final boolean f5623t;

    public v(Object obj, Class cls, String str, String str2, int i5) {
        super(obj, cls, str, str2, (i5 & 1) == 1);
        this.f5623t = (i5 & 2) == 2;
    }

    @Override // v3.d
    public z3.a c() {
        return this.f5623t ? this : super.c();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            return k().equals(vVar.k()) && j().equals(vVar.j()) && n().equals(vVar.n()) && n.a(g(), vVar.g());
        }
        if (obj instanceof z3.h) {
            return obj.equals(c());
        }
        return false;
    }

    public int hashCode() {
        return (((k().hashCode() * 31) + j().hashCode()) * 31) + n().hashCode();
    }

    protected z3.h o() {
        if (this.f5623t) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (z3.h) super.l();
    }

    public String toString() {
        z3.a aVarC = c();
        if (aVarC != this) {
            return aVarC.toString();
        }
        return "property " + j() + " (Kotlin reflection is not available)";
    }
}
