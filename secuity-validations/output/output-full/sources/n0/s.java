package n0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s extends t {

    /* renamed from: a, reason: collision with root package name */
    public final m0.d f2277a;

    /* renamed from: b, reason: collision with root package name */
    public final g f2278b;

    public s(m0.d dVar) {
        g gVarA;
        this.f2277a = dVar;
        long j4 = dVar.f2145e;
        if ((j4 >>> 32) == (4294967295L & j4) && j4 == dVar.f2146f && j4 == dVar.f2147g && j4 == dVar.f2148h) {
            gVarA = null;
        } else {
            gVarA = h.a();
            g.a(gVarA, dVar);
        }
        this.f2278b = gVarA;
    }

    @Override // n0.t
    public final m0.c a() {
        m0.d dVar = this.f2277a;
        return new m0.c(dVar.f2141a, dVar.f2142b, dVar.f2143c, dVar.f2144d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return p3.g.a(this.f2277a, ((s) obj).f2277a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2277a.hashCode();
    }
}
