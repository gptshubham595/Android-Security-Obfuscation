package c4;

import i3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(m3.d dVar) {
        Object objA;
        if (dVar instanceof h4.h) {
            return ((h4.h) dVar).toString();
        }
        try {
            p.a aVar = i3.p.f2818m;
            objA = i3.p.a(dVar + '@' + b(dVar));
        } catch (Throwable th) {
            p.a aVar2 = i3.p.f2818m;
            objA = i3.p.a(i3.q.a(th));
        }
        if (i3.p.b(objA) != null) {
            objA = dVar.getClass().getName() + '@' + b(dVar);
        }
        return (String) objA;
    }
}
