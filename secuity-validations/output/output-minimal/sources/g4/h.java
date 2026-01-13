package g4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h extends g {
    public /* synthetic */ h(f4.c cVar, m3.g gVar, int i5, e4.a aVar, int i6, v3.h hVar) {
        this(cVar, (i6 & 2) != 0 ? m3.h.f3540m : gVar, (i6 & 4) != 0 ? -3 : i5, (i6 & 8) != 0 ? e4.a.f1940m : aVar);
    }

    @Override // g4.e
    protected e g(m3.g gVar, int i5, e4.a aVar) {
        return new h(this.f2323p, gVar, i5, aVar);
    }

    @Override // g4.e
    public f4.c h() {
        return this.f2323p;
    }

    @Override // g4.g
    protected Object r(f4.d dVar, m3.d dVar2) {
        Object objA = this.f2323p.a(dVar, dVar2);
        return objA == n3.b.e() ? objA : i3.x.f2830a;
    }

    public h(f4.c cVar, m3.g gVar, int i5, e4.a aVar) {
        super(cVar, gVar, i5, aVar);
    }
}
