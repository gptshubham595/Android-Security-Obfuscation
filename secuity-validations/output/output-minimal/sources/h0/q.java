package h0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private final int f2400a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f2401b;

    public q(int i5, Integer num) {
        this.f2400a = i5;
        this.f2401b = num;
    }

    public final int a() {
        return this.f2400a;
    }

    public final Integer b() {
        return this.f2401b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f2400a == qVar.f2400a && v3.n.a(this.f2401b, qVar.f2401b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f2400a) * 31;
        Integer num = this.f2401b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ObjectLocation(group=" + this.f2400a + ", dataOffset=" + this.f2401b + ')';
    }
}
