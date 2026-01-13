package m;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i implements s {

    /* renamed from: a, reason: collision with root package name */
    public final s f2084a;

    /* renamed from: b, reason: collision with root package name */
    public final s f2085b;

    public i(s sVar, s sVar2) {
        this.f2084a = sVar;
        this.f2085b = sVar2;
    }

    @Override // m.s
    public final int a(w1.c cVar, w1.i iVar) {
        int iA = this.f2084a.a(cVar, iVar) - this.f2085b.a(cVar, iVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // m.s
    public final int b(w1.c cVar) {
        int iB = this.f2084a.b(cVar) - this.f2085b.b(cVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // m.s
    public final int c(w1.c cVar) {
        int iC = this.f2084a.c(cVar) - this.f2085b.c(cVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // m.s
    public final int d(w1.c cVar, w1.i iVar) {
        int iD = this.f2084a.d(cVar, iVar) - this.f2085b.d(cVar, iVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return p3.g.a(iVar.f2084a, this.f2084a) && p3.g.a(iVar.f2085b, this.f2085b);
    }

    public final int hashCode() {
        return this.f2085b.hashCode() + (this.f2084a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f2084a + " - " + this.f2085b + ')';
    }
}
