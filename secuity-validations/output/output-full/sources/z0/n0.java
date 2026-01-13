package z0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n0 extends p3.h implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j[] f3897f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(j[] jVarArr, int i4) {
        super(2);
        this.f3896e = i4;
        this.f3897f = jVarArr;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f3896e) {
            case 0:
                return Float.valueOf(i0.c((c0) obj, true, this.f3897f, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(i0.c((c0) obj, false, this.f3897f, ((Number) obj2).floatValue()));
        }
    }
}
