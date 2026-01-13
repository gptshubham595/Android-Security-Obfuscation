package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n {
    public static final void a(k kVar, t0 t0Var) {
        c(kVar, new u0(t0Var));
    }

    public static final l b(m3.d dVar) {
        if (!(dVar instanceof h4.h)) {
            return new l(dVar, 1);
        }
        l lVarK = ((h4.h) dVar).k();
        if (lVarK != null) {
            if (!lVarK.P()) {
                lVarK = null;
            }
            if (lVarK != null) {
                return lVarK;
            }
        }
        return new l(dVar, 2);
    }

    public static final void c(k kVar, j jVar) {
        if (!(kVar instanceof l)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((l) kVar).E(jVar);
    }
}
