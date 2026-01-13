package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3.c f1203e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3.c f1204f;

    public /* synthetic */ n(o3.c cVar, o3.c cVar2, int i4) {
        this.f1202d = i4;
        this.f1203e = cVar;
        this.f1204f = cVar2;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f1202d) {
            case 0:
                this.f1203e.h(obj);
                this.f1204f.h(obj);
                break;
            default:
                this.f1203e.h(obj);
                this.f1204f.h(obj);
                break;
        }
        return d3.n.f1059a;
    }
}
