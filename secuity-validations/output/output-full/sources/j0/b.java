package j0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends j3.c {

    /* renamed from: g, reason: collision with root package name */
    public y3.b f1767g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f1768h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f1769i;

    /* renamed from: j, reason: collision with root package name */
    public int f1770j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, j3.c cVar2) {
        super(cVar2);
        this.f1769i = cVar;
    }

    @Override // j3.a
    public final Object l(Object obj) {
        this.f1768h = obj;
        this.f1770j |= Integer.MIN_VALUE;
        return this.f1769i.e(this);
    }
}
