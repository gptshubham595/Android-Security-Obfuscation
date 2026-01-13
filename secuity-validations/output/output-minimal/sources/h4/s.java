package h4;

import c4.t1;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f2507a;

    /* renamed from: b, reason: collision with root package name */
    public static final t1 f2508b;

    static {
        s sVar = new s();
        f2507a = sVar;
        e0.f("kotlinx.coroutines.fast.service.loader", true);
        f2508b = sVar.a();
    }

    private s() {
    }

    private final t1 a() {
        Object next;
        t1 t1VarE;
        try {
            List listG = a4.g.g(a4.g.c(ServiceLoader.load(r.class, r.class.getClassLoader()).iterator()));
            Iterator it = listG.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((r) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((r) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            r rVar = (r) next;
            if (rVar != null && (t1VarE = t.e(rVar, listG)) != null) {
                return t1VarE;
            }
            t.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            t.b(th, null, 2, null);
            return null;
        }
    }
}
