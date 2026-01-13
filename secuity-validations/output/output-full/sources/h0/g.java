package h0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g implements m {

    /* renamed from: a, reason: collision with root package name */
    public final m f1349a;

    /* renamed from: b, reason: collision with root package name */
    public final m f1350b;

    public g(m mVar, m mVar2) {
        this.f1349a = mVar;
        this.f1350b = mVar2;
    }

    @Override // h0.m
    public final boolean a(o3.c cVar) {
        return this.f1349a.a(cVar) && this.f1350b.a(cVar);
    }

    @Override // h0.m
    public final Object b(Object obj, o3.e eVar) {
        return this.f1350b.b(this.f1349a.b(obj, eVar), eVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return p3.g.a(this.f1349a, gVar.f1349a) && p3.g.a(this.f1350b, gVar.f1350b);
    }

    public final int hashCode() {
        return (this.f1350b.hashCode() * 31) + this.f1349a.hashCode();
    }

    public final String toString() {
        return "[" + ((String) b("", f.f1348e)) + ']';
    }
}
