package t2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends o.d {

    /* renamed from: a, reason: collision with root package name */
    public final b f2901a;

    public g(b bVar) {
        p3.g.e(bVar, "latestEvent");
        this.f2901a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && g.class == obj.getClass() && p3.g.a(this.f2901a, ((g) obj).f2901a);
    }

    public final int hashCode() {
        return this.f2901a.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.f2901a + ", direction=-1)";
    }
}
