package n0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r extends t {

    /* renamed from: a, reason: collision with root package name */
    public final m0.c f2276a;

    public r(m0.c cVar) {
        this.f2276a = cVar;
    }

    @Override // n0.t
    public final m0.c a() {
        return this.f2276a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return p3.g.a(this.f2276a, ((r) obj).f2276a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2276a.hashCode();
    }
}
