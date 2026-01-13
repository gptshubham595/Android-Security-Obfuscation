package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements o3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0.l f3330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f3331e;

    public /* synthetic */ r(d0.l lVar, f2 f2Var) {
        this.f3330d = lVar;
        this.f3331e = f2Var;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        boolean z4 = obj2 instanceof i;
        d0.l lVar = this.f3330d;
        if (z4) {
            lVar.f1039f.b((i) obj2);
        } else {
            boolean z5 = obj2 instanceof a2;
            f2 f2Var = this.f3331e;
            if (z5) {
                a2 a2Var = (a2) obj2;
                if (!(a2Var.f3137a instanceof n)) {
                    s.f(f2Var, iIntValue, obj2);
                    lVar.d(a2Var);
                }
            } else if (obj2 instanceof r1) {
                s.f(f2Var, iIntValue, obj2);
                ((r1) obj2).d();
            }
        }
        return d3.n.f1059a;
    }
}
