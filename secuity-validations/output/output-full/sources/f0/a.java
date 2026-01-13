package f0;

import v.r0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1139f;

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f1137d = i4;
        this.f1138e = obj;
        this.f1139f = obj2;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        long j4;
        switch (this.f1137d) {
            case 0:
                m mVar = (m) obj;
                synchronized (p.f1209c) {
                    j4 = p.f1211e;
                    p.f1211e = 1 + j4;
                }
                return new d(j4, mVar, (o3.c) this.f1138e, (o3.c) this.f1139f);
            default:
                r0 r0Var = (r0) this.f1138e;
                Object obj2 = r0Var.f3332a;
                w3.g gVar = (w3.g) this.f1139f;
                synchronized (obj2) {
                    r0Var.f3333b.remove(gVar);
                }
                return d3.n.f1059a;
        }
    }
}
