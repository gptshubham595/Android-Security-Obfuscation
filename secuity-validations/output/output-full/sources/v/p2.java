package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p2 implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3296a;

    public p2(Object obj) {
        this.f3296a = obj;
    }

    @Override // v.q2
    public final Object a(m1 m1Var) {
        return this.f3296a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p2) && p3.g.a(this.f3296a, ((p2) obj).f3296a);
    }

    public final int hashCode() {
        Object obj = this.f3296a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f3296a + ')';
    }
}
