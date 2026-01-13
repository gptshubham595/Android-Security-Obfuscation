package o3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j extends a {
    public j(m3.d dVar) {
        super(dVar);
        if (dVar != null && dVar.d() != m3.h.f3540m) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // m3.d
    public m3.g d() {
        return m3.h.f3540m;
    }
}
