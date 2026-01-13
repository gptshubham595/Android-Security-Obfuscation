package c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p1 extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f797e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1.d1 f798f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f799g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(boolean z4, b1.d1 d1Var, String str) {
        super(0);
        this.f797e = z4;
        this.f798f = d1Var;
        this.f799g = str;
    }

    @Override // o3.a
    public final Object a() {
        if (this.f797e) {
            b1.d1 d1Var = this.f798f;
            String str = this.f799g;
            d1Var.getClass();
            x2.a aVar = (x2.a) d1Var.f334e;
            synchronized (aVar.f3754c) {
            }
        }
        return d3.n.f1059a;
    }
}
