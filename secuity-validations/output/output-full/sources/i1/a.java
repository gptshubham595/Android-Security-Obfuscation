package i1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1630a;

    /* renamed from: b, reason: collision with root package name */
    public final d3.c f1631b;

    public a(String str, d3.c cVar) {
        this.f1630a = str;
        this.f1631b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return p3.g.a(this.f1630a, aVar.f1630a) && p3.g.a(this.f1631b, aVar.f1631b);
    }

    public final int hashCode() {
        String str = this.f1630a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        d3.c cVar = this.f1631b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f1630a + ", action=" + this.f1631b + ')';
    }
}
