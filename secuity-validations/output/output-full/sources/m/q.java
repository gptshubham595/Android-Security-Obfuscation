package m;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q implements s {

    /* renamed from: a, reason: collision with root package name */
    public final s f2103a;

    /* renamed from: b, reason: collision with root package name */
    public final s f2104b;

    public q(s sVar, s sVar2) {
        this.f2103a = sVar;
        this.f2104b = sVar2;
    }

    @Override // m.s
    public final int a(w1.c cVar, w1.i iVar) {
        return Math.max(this.f2103a.a(cVar, iVar), this.f2104b.a(cVar, iVar));
    }

    @Override // m.s
    public final int b(w1.c cVar) {
        return Math.max(this.f2103a.b(cVar), this.f2104b.b(cVar));
    }

    @Override // m.s
    public final int c(w1.c cVar) {
        return Math.max(this.f2103a.c(cVar), this.f2104b.c(cVar));
    }

    @Override // m.s
    public final int d(w1.c cVar, w1.i iVar) {
        return Math.max(this.f2103a.d(cVar, iVar), this.f2104b.d(cVar, iVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return p3.g.a(qVar.f2103a, this.f2103a) && p3.g.a(qVar.f2104b, this.f2104b);
    }

    public final int hashCode() {
        return (this.f2104b.hashCode() * 31) + this.f2103a.hashCode();
    }

    public final String toString() {
        return "(" + this.f2103a + " ∪ " + this.f2104b + ')';
    }
}
