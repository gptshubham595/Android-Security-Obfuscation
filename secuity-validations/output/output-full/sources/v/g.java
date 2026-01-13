package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public static final g f3221e = new g(0);

    /* renamed from: f, reason: collision with root package name */
    public static final g f3222f = new g(1);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3223d;

    public /* synthetic */ g(int i4) {
        this.f3223d = i4;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f3223d) {
            case 0:
                q qVar = (q) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!qVar.M(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qVar.P();
                }
                break;
            default:
                q qVar2 = (q) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!qVar2.M(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qVar2.P();
                }
                break;
        }
        return d3.n.f1059a;
    }
}
