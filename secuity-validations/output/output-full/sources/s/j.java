package s;

import z0.i0;
import z0.l0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends p3.h implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2765e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2766f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2767g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2768h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f2769i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar, v vVar, d0 d0Var, int i4) {
        super(2);
        d0.f fVar = b3.c.f584a;
        this.f2767g = bVar;
        this.f2768h = vVar;
        this.f2769i = d0Var;
        this.f2766f = i4;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        int i4 = this.f2765e;
        d3.n nVar = d3.n.f1059a;
        int i5 = this.f2766f;
        Object obj3 = this.f2769i;
        Object obj4 = this.f2768h;
        Object obj5 = this.f2767g;
        v.q qVar = (v.q) obj;
        ((Number) obj2).intValue();
        switch (i4) {
            case 0:
                d0.f fVar = b3.c.f584a;
                k.a((b) obj5, (v) obj4, (d0) obj3, qVar, v.y.p(i5 | 1));
                break;
            default:
                i0.b((l0) obj5, (h0.m) obj4, (o3.e) obj3, qVar, v.y.p(i5 | 1));
                break;
        }
        return nVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l0 l0Var, h0.m mVar, o3.e eVar, int i4) {
        super(2);
        this.f2767g = l0Var;
        this.f2768h = mVar;
        this.f2769i = eVar;
        this.f2766f = i4;
    }
}
