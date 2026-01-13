package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final k.c b(j jVar) {
        int iA = c1.a(4);
        int iA2 = c1.a(2);
        k.c cVarT0 = jVar.X().T0();
        if (cVarT0 == null || (cVarT0.S0() & iA) == 0) {
            return null;
        }
        while (cVarT0 != null && (cVarT0.X0() & iA2) == 0) {
            if ((cVarT0.X0() & iA) != 0) {
                return cVarT0;
            }
            cVarT0 = cVarT0.T0();
        }
        return null;
    }
}
