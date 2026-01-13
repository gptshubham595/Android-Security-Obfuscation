package androidx.compose.ui.focus;

import d1.g0;
import java.util.Comparator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class n implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final n f219a = new n();

    private n() {
    }

    private final x.c b(g0 g0Var) {
        x.c cVar = new x.c(new g0[16], 0);
        while (g0Var != null) {
            cVar.a(0, g0Var);
            g0Var = g0Var.x0();
        }
        return cVar;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(j jVar, j jVar2) {
        int i5 = 0;
        if (!l.g(jVar) || !l.g(jVar2)) {
            if (l.g(jVar)) {
                return -1;
            }
            return l.g(jVar2) ? 1 : 0;
        }
        g0 g0VarJ = d1.k.j(jVar);
        g0 g0VarJ2 = d1.k.j(jVar2);
        if (v3.n.a(g0VarJ, g0VarJ2)) {
            return 0;
        }
        x.c cVarB = b(g0VarJ);
        x.c cVarB2 = b(g0VarJ2);
        int iMin = Math.min(cVarB.k() - 1, cVarB2.k() - 1);
        if (iMin >= 0) {
            while (v3.n.a(cVarB.f5856m[i5], cVarB2.f5856m[i5])) {
                if (i5 != iMin) {
                    i5++;
                }
            }
            return v3.n.f(((g0) cVarB.f5856m[i5]).y0(), ((g0) cVarB2.f5856m[i5]).y0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
