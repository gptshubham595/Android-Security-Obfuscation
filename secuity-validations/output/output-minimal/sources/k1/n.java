package k1;

import i.j0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n {
    public static final k a(m mVar) {
        k kVarC = mVar.c();
        if (kVarC != null && kVarC.p() && !kVarC.o()) {
            kVarC = kVarC.i();
            j0 j0Var = new j0(mVar.n().size());
            j0Var.m(mVar.n());
            while (j0Var.g()) {
                m mVar2 = (m) j0Var.r(j0Var.f2644b - 1);
                k kVarC2 = mVar2.c();
                if (kVarC2 != null && !kVarC2.p()) {
                    kVarC.q(kVarC2);
                    if (!kVarC2.o()) {
                        j0Var.m(mVar2.n());
                    }
                }
            }
        }
        return kVarC;
    }
}
