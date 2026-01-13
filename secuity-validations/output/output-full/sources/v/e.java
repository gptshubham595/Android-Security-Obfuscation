package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f3182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f3183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p3.m f3184f;

    public e(d dVar, f fVar, p3.m mVar) {
        this.f3182d = dVar;
        this.f3183e = fVar;
        this.f3184f = mVar;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        int i4;
        d dVar = this.f3182d;
        dVar.f3170a = null;
        dVar.f3171b = null;
        d0.a aVar = this.f3183e.f3191g;
        int i5 = this.f3184f.f2529d;
        do {
            i4 = aVar.get();
        } while (!aVar.compareAndSet(i4, ((i4 >>> 27) & 15) == i5 ? i4 - 1 : i4));
        return d3.n.f1059a;
    }
}
