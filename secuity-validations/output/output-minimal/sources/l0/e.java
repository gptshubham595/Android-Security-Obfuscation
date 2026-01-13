package l0;

import b1.i;
import b1.j;
import d1.b2;
import d1.c2;
import d1.d2;
import d1.k;
import u3.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(d dVar, long j5) {
        if (!dVar.X().c1()) {
            return false;
        }
        i iVarS = k.j(dVar).s();
        if (!iVarS.w()) {
            return false;
        }
        long jE = j.e(iVarS);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
        float fD1 = ((int) (dVar.D1() >> 32)) + fIntBitsToFloat;
        float fD12 = ((int) (dVar.D1() & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j5 >> 32));
        if (fIntBitsToFloat <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fD1) {
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j5 & 4294967295L));
            if (fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fD12) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f fVar, b bVar) {
        fVar.u0(bVar);
        fVar.k0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(c2 c2Var, l lVar) {
        if (lVar.i(c2Var) != b2.f1603m) {
            return;
        }
        d2.a(c2Var, lVar);
    }
}
