package o0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f2396f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i4) {
        super(1);
        this.f2395e = i4;
        this.f2396f = qVar;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f2395e) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                return Double.valueOf(this.f2396f.f2407m.a(o.d.i(dDoubleValue, r10.f2399e, r10.f2400f)));
            default:
                return Double.valueOf(o.d.i(this.f2396f.f2405k.a(((Number) obj).doubleValue()), r10.f2399e, r10.f2400f));
        }
    }
}
