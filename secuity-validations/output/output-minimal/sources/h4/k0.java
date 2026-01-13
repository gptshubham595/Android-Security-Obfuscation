package h4;

import c4.d2;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f2483a = new d0("NO_THREAD_ELEMENTS");

    /* renamed from: b, reason: collision with root package name */
    private static final u3.p f2484b = new u3.p() { // from class: h4.h0
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return k0.d(obj, (g.b) obj2);
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private static final u3.p f2485c = new u3.p() { // from class: h4.i0
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return k0.e((d2) obj, (g.b) obj2);
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private static final u3.p f2486d = new u3.p() { // from class: h4.j0
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return k0.h((o0) obj, (g.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, g.b bVar) {
        if (!(bVar instanceof d2)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d2 e(d2 d2Var, g.b bVar) {
        if (d2Var != null) {
            return d2Var;
        }
        if (bVar instanceof d2) {
            return (d2) bVar;
        }
        return null;
    }

    public static final void f(m3.g gVar, Object obj) {
        if (obj == f2483a) {
            return;
        }
        if (obj instanceof o0) {
            ((o0) obj).b(gVar);
            return;
        }
        Object objZ = gVar.z(null, f2485c);
        v3.n.c(objZ, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((d2) objZ).x(gVar, obj);
    }

    public static final Object g(m3.g gVar) {
        Object objZ = gVar.z(0, f2484b);
        v3.n.b(objZ);
        return objZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 h(o0 o0Var, g.b bVar) {
        if (bVar instanceof d2) {
            d2 d2Var = (d2) bVar;
            o0Var.a(d2Var, d2Var.A(o0Var.f2493a));
        }
        return o0Var;
    }

    public static final Object i(m3.g gVar, Object obj) {
        if (obj == null) {
            obj = g(gVar);
        }
        if (obj == 0) {
            return f2483a;
        }
        if (obj instanceof Integer) {
            return gVar.z(new o0(gVar, ((Number) obj).intValue()), f2486d);
        }
        v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((d2) obj).A(gVar);
    }
}
