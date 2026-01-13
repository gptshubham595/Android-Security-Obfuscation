package d0;

import v.p1;
import v.q;
import v.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements o3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1006f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1007g;

    public /* synthetic */ c(int i4, int i5, Object obj, Object obj2) {
        this.f1004d = i5;
        this.f1005e = obj;
        this.f1007g = obj2;
        this.f1006f = i4;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f1004d) {
            case 0:
                ((Integer) obj2).intValue();
                int iP = y.p(this.f1006f) | 1;
                ((f) this.f1005e).e(this.f1007g, (q) obj, iP);
                break;
            case 1:
                ((Integer) obj2).getClass();
                y.a((p1) this.f1007g, (f) this.f1005e, (q) obj, y.p(this.f1006f | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                y.b((p1[]) this.f1005e, (o3.e) this.f1007g, (q) obj, y.p(this.f1006f | 1));
                break;
        }
        return d3.n.f1059a;
    }

    public /* synthetic */ c(p1 p1Var, f fVar, int i4) {
        this.f1004d = 1;
        this.f1007g = p1Var;
        this.f1005e = fVar;
        this.f1006f = i4;
    }
}
