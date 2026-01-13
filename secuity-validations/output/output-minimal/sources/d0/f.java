package d0;

import v.u2;
import v.w2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f1532a = new Object();

    public static final int a(int i5, int i6) {
        return i5 << (((i6 % 10) * 3) + 1);
    }

    public static final b b(int i5, boolean z4, Object obj) {
        return new e(i5, z4, obj);
    }

    public static final int c(int i5) {
        return a(2, i5);
    }

    public static final b d(int i5, boolean z4, Object obj, v.l lVar, int i6) {
        if (v.v.L()) {
            v.v.U(-1573003438, i6, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:1371)");
        }
        Object objJ = lVar.j();
        if (objJ == v.l.f5366a.a()) {
            objJ = new e(i5, z4, obj);
            lVar.A(objJ);
        }
        e eVar = (e) objJ;
        eVar.q(obj);
        if (v.v.L()) {
            v.v.T();
        }
        return eVar;
    }

    public static final boolean e(u2 u2Var, u2 u2Var2) {
        if (u2Var == null) {
            return true;
        }
        if (!(u2Var instanceof w2) || !(u2Var2 instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) u2Var;
        return !w2Var.u() || v3.n.a(u2Var, u2Var2) || v3.n.a(w2Var.h(), ((w2) u2Var2).h());
    }

    public static final int f(int i5) {
        return a(1, i5);
    }
}
