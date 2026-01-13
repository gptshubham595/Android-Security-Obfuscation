package c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f2 extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f716e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f717f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f718g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f719h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2(Object obj, Object obj2, Object obj3, int i4) {
        super(0);
        this.f716e = i4;
        this.f717f = obj;
        this.f718g = obj2;
        this.f719h = obj3;
    }

    @Override // o3.a
    public final Object a() {
        switch (this.f716e) {
            case 0:
                b bVar = (b) this.f717f;
                bVar.removeOnAttachStateChangeListener((z) this.f718g);
                q1 q1Var = (q1) this.f719h;
                p3.g.e(q1Var, "listener");
                r3.a.A(bVar).f2059a.remove(q1Var);
                break;
            default:
                p3.n nVar = (p3.n) this.f717f;
                n0.y yVar = ((l.a) this.f718g).f1870s;
                b1.m0 m0Var = (b1.m0) this.f719h;
                p0.b bVar2 = m0Var.f452d;
                nVar.f2530d = yVar.a(bVar2.D(), bVar2.f2496d.f2493b, m0Var);
                break;
        }
        return d3.n.f1059a;
    }
}
