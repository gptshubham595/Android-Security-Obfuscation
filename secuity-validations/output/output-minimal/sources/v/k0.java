package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5346a;

    /* renamed from: b, reason: collision with root package name */
    private final x f5347b;

    public k0(h0.l lVar, boolean z4, x xVar) {
        this.f5346a = z4;
        this.f5347b = xVar;
    }

    public final h0.l a() {
        if (this.f5346a) {
            return null;
        }
        this.f5347b.k();
        v3.n.a(null, null);
        return null;
    }

    public /* synthetic */ k0(h0.l lVar, boolean z4, x xVar, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? null : lVar, (i5 & 2) != 0 ? false : z4, xVar);
    }
}
