package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends j3.c {

    /* renamed from: g, reason: collision with root package name */
    public a4.s f3987g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f3988h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a1.d f3989i;

    /* renamed from: j, reason: collision with root package name */
    public int f3990j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(a1.d dVar, h3.d dVar2) {
        super(dVar2);
        this.f3989i = dVar;
    }

    @Override // j3.a
    public final Object l(Object obj) {
        this.f3988h = obj;
        this.f3990j |= Integer.MIN_VALUE;
        return this.f3989i.c(null, this);
    }
}
