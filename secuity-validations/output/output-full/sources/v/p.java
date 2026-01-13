package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p implements o3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3287d;

    public p(Object obj) {
        this.f3287d = obj;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        q qVar = (q) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (qVar.M(iIntValue & 1, (iIntValue & 3) != 2)) {
            throw null;
        }
        qVar.P();
        return d3.n.f1059a;
    }
}
