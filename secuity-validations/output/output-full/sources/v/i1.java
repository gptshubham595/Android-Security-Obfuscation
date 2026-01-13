package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i1 extends j3.c {

    /* renamed from: g, reason: collision with root package name */
    public o3.c f3230g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f3231h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c1.y0 f3232i;

    /* renamed from: j, reason: collision with root package name */
    public int f3233j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(c1.y0 y0Var, j3.c cVar) {
        super(cVar);
        this.f3232i = y0Var;
    }

    @Override // j3.a
    public final Object l(Object obj) {
        this.f3231h = obj;
        this.f3233j |= Integer.MIN_VALUE;
        return this.f3232i.r(null, this);
    }
}
