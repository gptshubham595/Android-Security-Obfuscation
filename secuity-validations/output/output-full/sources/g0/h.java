package g0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f1311a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f1312b;

    public h(int i4, Integer num) {
        this.f1311a = i4;
        this.f1312b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f1311a == hVar.f1311a && p3.g.a(this.f1312b, hVar.f1312b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f1311a) * 31;
        Integer num = this.f1312b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.f1311a + ", dataOffset=" + this.f1312b + ')';
    }
}
