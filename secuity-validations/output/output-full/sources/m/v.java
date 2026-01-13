package m;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v extends p3.h implements o3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3.c f2129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(o3.c cVar) {
        super(3);
        this.f2129e = cVar;
    }

    @Override // o3.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        v.q qVar = (v.q) obj2;
        ((Number) obj3).intValue();
        qVar.T(-1608161351);
        o3.c cVar = this.f2129e;
        boolean zD = qVar.d(cVar);
        Object objJ = qVar.J();
        if (zD || objJ == v.k.f3242a) {
            objJ = new g(cVar);
            qVar.b0(objJ);
        }
        g gVar = (g) objJ;
        qVar.n(false);
        return gVar;
    }
}
