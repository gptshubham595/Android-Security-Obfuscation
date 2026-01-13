package s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private final n.a f4637a;

    /* renamed from: b, reason: collision with root package name */
    private final n.a f4638b;

    /* renamed from: c, reason: collision with root package name */
    private final n.a f4639c;

    /* renamed from: d, reason: collision with root package name */
    private final n.a f4640d;

    /* renamed from: e, reason: collision with root package name */
    private final n.a f4641e;

    public s(n.a aVar, n.a aVar2, n.a aVar3, n.a aVar4, n.a aVar5) {
        this.f4637a = aVar;
        this.f4638b = aVar2;
        this.f4639c = aVar3;
        this.f4640d = aVar4;
        this.f4641e = aVar5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return v3.n.a(this.f4637a, sVar.f4637a) && v3.n.a(this.f4638b, sVar.f4638b) && v3.n.a(this.f4639c, sVar.f4639c) && v3.n.a(this.f4640d, sVar.f4640d) && v3.n.a(this.f4641e, sVar.f4641e);
    }

    public int hashCode() {
        return (((((((this.f4637a.hashCode() * 31) + this.f4638b.hashCode()) * 31) + this.f4639c.hashCode()) * 31) + this.f4640d.hashCode()) * 31) + this.f4641e.hashCode();
    }

    public String toString() {
        return "Shapes(extraSmall=" + this.f4637a + ", small=" + this.f4638b + ", medium=" + this.f4639c + ", large=" + this.f4640d + ", extraLarge=" + this.f4641e + ')';
    }

    public /* synthetic */ s(n.a aVar, n.a aVar2, n.a aVar3, n.a aVar4, n.a aVar5, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? r.f4631a.b() : aVar, (i5 & 2) != 0 ? r.f4631a.e() : aVar2, (i5 & 4) != 0 ? r.f4631a.d() : aVar3, (i5 & 8) != 0 ? r.f4631a.c() : aVar4, (i5 & 16) != 0 ? r.f4631a.a() : aVar5);
    }
}
