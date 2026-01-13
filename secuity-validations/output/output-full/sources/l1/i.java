package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends k {

    /* renamed from: a, reason: collision with root package name */
    public final String f1981a;

    /* renamed from: b, reason: collision with root package name */
    public final e0 f1982b;

    public i(String str, e0 e0Var) {
        this.f1981a = str;
        this.f1982b = e0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return p3.g.a(this.f1981a, iVar.f1981a) && p3.g.a(this.f1982b, iVar.f1982b);
    }

    public final int hashCode() {
        int iHashCode = this.f1981a.hashCode() * 31;
        e0 e0Var = this.f1982b;
        return (iHashCode + (e0Var != null ? e0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Clickable(tag=" + this.f1981a + ')';
    }
}
