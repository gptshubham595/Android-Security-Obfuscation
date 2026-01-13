package s;

import p0.x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final long f4555a;

    /* renamed from: b, reason: collision with root package name */
    private final r.d f4556b;

    public /* synthetic */ l(long j5, r.d dVar, v3.h hVar) {
        this(j5, dVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return x0.l(this.f4555a, lVar.f4555a) && v3.n.a(this.f4556b, lVar.f4556b);
    }

    public int hashCode() {
        int iR = x0.r(this.f4555a) * 31;
        r.d dVar = this.f4556b;
        return iR + (dVar != null ? dVar.hashCode() : 0);
    }

    public String toString() {
        return "RippleConfiguration(color=" + ((Object) x0.s(this.f4555a)) + ", rippleAlpha=" + this.f4556b + ')';
    }

    private l(long j5, r.d dVar) {
        this.f4555a = j5;
        this.f4556b = dVar;
    }

    public /* synthetic */ l(long j5, r.d dVar, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? x0.f4075b.e() : j5, (i5 & 2) != 0 ? null : dVar, null);
    }
}
