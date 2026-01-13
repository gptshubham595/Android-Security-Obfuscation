package e0;

import i.m0;
import java.util.Map;
import u3.l;
import v.h0;
import v.s2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final s2 f1911a = h0.j(new u3.a() { // from class: e0.d
        @Override // u3.a
        public final Object a() {
            return e.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final b b() {
        return null;
    }

    public static final b c(Map map, l lVar) {
        return new c(map, lVar);
    }

    public static final s2 e() {
        return f1911a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 f(Map map) {
        m0 m0Var = new m0(map.size());
        m0Var.s(map);
        return m0Var;
    }
}
