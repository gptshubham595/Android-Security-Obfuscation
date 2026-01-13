package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o1 {
    public static final n1 a(m3.g gVar) {
        n1 n1Var = (n1) gVar.a(n1.f5395l);
        if (n1Var != null) {
            return n1Var;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final Object b(u3.l lVar, m3.d dVar) {
        return a(dVar.d()).y(lVar, dVar);
    }
}
