package a4;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l extends g {

    /* renamed from: h, reason: collision with root package name */
    public final j3.i f92h;

    /* JADX WARN: Multi-variable type inference failed */
    public l(o3.f fVar, z3.e eVar, h3.i iVar, int i4, y3.a aVar) {
        super(eVar, iVar, i4, aVar);
        this.f92h = (j3.i) fVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [j3.i, o3.f] */
    @Override // a4.g
    public final g b(h3.i iVar, int i4, y3.a aVar) {
        return new l(this.f92h, this.f77g, iVar, i4, aVar);
    }

    @Override // a4.g
    public final Object e(z3.f fVar, j3.c cVar) throws Throwable {
        i iVar = new i(this, fVar, null);
        b4.r rVar = new b4.r(cVar.j(), cVar);
        Object objL = r3.a.L(rVar, rVar, iVar);
        return objL == i3.a.f1753d ? objL : d3.n.f1059a;
    }
}
