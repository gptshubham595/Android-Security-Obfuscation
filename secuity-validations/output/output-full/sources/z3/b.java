package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends j3.c {

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f3999g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f4000h;

    /* renamed from: i, reason: collision with root package name */
    public int f4001i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, h3.d dVar) {
        super(dVar);
        this.f4000h = cVar;
    }

    @Override // j3.a
    public final Object l(Object obj) {
        this.f3999g = obj;
        this.f4001i |= Integer.MIN_VALUE;
        return this.f4000h.b(null, this);
    }
}
