package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends k {

    /* renamed from: a, reason: collision with root package name */
    public final String f1984a;

    /* renamed from: b, reason: collision with root package name */
    public final e0 f1985b;

    public j(String str, e0 e0Var) {
        this.f1984a = str;
        this.f1985b = e0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return p3.g.a(this.f1984a, jVar.f1984a) && p3.g.a(this.f1985b, jVar.f1985b);
    }

    public final int hashCode() {
        int iHashCode = this.f1984a.hashCode() * 31;
        e0 e0Var = this.f1985b;
        return (iHashCode + (e0Var != null ? e0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Url(url=" + this.f1984a + ')';
    }
}
