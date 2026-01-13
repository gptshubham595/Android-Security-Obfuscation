package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d implements c4.g0 {

    /* renamed from: m, reason: collision with root package name */
    private final m3.g f2462m;

    public d(m3.g gVar) {
        this.f2462m = gVar;
    }

    @Override // c4.g0
    public m3.g getCoroutineContext() {
        return this.f2462m;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
