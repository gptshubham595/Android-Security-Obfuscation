package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3.c f1143d;

    public b(o3.c cVar) {
        this.f1143d = cVar;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        long j4;
        m mVar = (m) obj;
        synchronized (p.f1209c) {
            j4 = p.f1211e;
            p.f1211e = 1 + j4;
        }
        return new g(j4, mVar, this.f1143d);
    }
}
