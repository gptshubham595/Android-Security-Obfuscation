package c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n0 extends p3.h implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f782e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f783f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o3.e f784g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b1.r1 f785h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(b1.r1 r1Var, z0 z0Var, o3.e eVar, int i4) {
        super(2);
        this.f785h = r1Var;
        this.f783f = z0Var;
        this.f784g = eVar;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f782e) {
            case 0:
                v.q qVar = (v.q) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (qVar.M(iIntValue & 1, (iIntValue & 3) != 2)) {
                    m1.a((w) this.f785h, this.f783f, this.f784g, qVar, 0);
                } else {
                    qVar.P();
                }
                break;
            default:
                ((Number) obj2).intValue();
                m1.a(this.f785h, this.f783f, this.f784g, (v.q) obj, v.y.p(1));
                break;
        }
        return d3.n.f1059a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(w wVar, z0 z0Var, o3.e eVar) {
        super(2);
        this.f785h = wVar;
        this.f783f = z0Var;
        this.f784g = eVar;
    }
}
