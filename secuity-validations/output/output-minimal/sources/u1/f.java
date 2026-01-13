package u1;

import java.util.List;
import java.util.Locale;
import n1.c0;
import n1.e0;
import n1.o2;
import n1.w;
import q1.h;
import x1.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {
    public static final w a(String str, o2 o2Var, List list, List list2, y1.d dVar, h.b bVar) {
        return new e(str, o2Var, list, list2, bVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(o2 o2Var) {
        c0 c0VarA;
        e0 e0VarW = o2Var.w();
        return !(((e0VarW == null || (c0VarA = e0VarW.a()) == null) ? null : n1.h.d(c0VarA.a())) == null ? false : n1.h.g(r1.j(), n1.h.f3623b.c()));
    }

    public static final int d(int i5, t1.e eVar) {
        Locale localeA;
        k.a aVar = x1.k.f6062b;
        if (x1.k.j(i5, aVar.b())) {
            return 2;
        }
        if (x1.k.j(i5, aVar.c())) {
            return 3;
        }
        if (x1.k.j(i5, aVar.d())) {
            return 0;
        }
        if (x1.k.j(i5, aVar.e())) {
            return 1;
        }
        if (!x1.k.j(i5, aVar.a()) && !x1.k.j(i5, aVar.f())) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (eVar == null || (localeA = eVar.d(0).a()) == null) {
            localeA = Locale.getDefault();
        }
        int iA = i2.a.a(localeA);
        return (iA == 0 || iA != 1) ? 2 : 3;
    }
}
