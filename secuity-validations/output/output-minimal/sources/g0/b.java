package g0;

import f0.l;
import i.y0;
import i3.n;
import i3.t;
import j3.n0;
import java.util.Map;
import x.f;
import y.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static e f2283a;

    public static final void b(e eVar, l lVar, l lVar2, Map map) {
        if (eVar.size() > 0) {
            e.b.a(eVar.get(0));
            if (map == null) {
                throw null;
            }
            throw null;
        }
    }

    public static final void c(l lVar, y0 y0Var) {
        e eVar = f2283a;
        if (eVar == null || eVar.isEmpty()) {
            return;
        }
        if (y0Var == null || f.a(y0Var) == null) {
            n0.b();
        }
        if (eVar.size() <= 0) {
            return;
        }
        e.b.a(eVar.get(0));
        throw null;
    }

    public static final void d(l lVar) {
        e eVar = f2283a;
        if (eVar == null || eVar.size() <= 0) {
            return;
        }
        e.b.a(eVar.get(0));
        throw null;
    }

    public static final n e(e eVar, l lVar, boolean z4, u3.l lVar2, u3.l lVar3) {
        if (eVar.size() <= 0) {
            return t.a(new a(lVar2, lVar3), null);
        }
        e.b.a(eVar.get(0));
        throw null;
    }
}
