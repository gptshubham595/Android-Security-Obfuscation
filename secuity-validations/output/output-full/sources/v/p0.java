package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f3288a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3289b;

    public p0(Integer num, Object obj) {
        this.f3288a = num;
        this.f3289b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f3288a.equals(p0Var.f3288a) && p3.g.a(this.f3289b, p0Var.f3289b);
    }

    public final int hashCode() {
        int iHashCode = this.f3288a.hashCode() * 31;
        Object obj = this.f3289b;
        return (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) + iHashCode;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f3288a + ", right=" + this.f3289b + ')';
    }
}
