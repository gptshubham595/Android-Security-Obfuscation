package g4;

import h4.k0;
import v3.d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {
    public static final Object b(m3.g gVar, Object obj, Object obj2, u3.p pVar, m3.d dVar) {
        Object objI = k0.i(gVar, obj2);
        try {
            w wVar = new w(dVar, gVar);
            Object objD = !(pVar instanceof o3.a) ? n3.b.d(pVar, obj, wVar) : ((u3.p) d0.c(pVar, 2)).f(obj, wVar);
            k0.f(gVar, objI);
            if (objD == n3.b.e()) {
                o3.h.c(dVar);
            }
            return objD;
        } catch (Throwable th) {
            k0.f(gVar, objI);
            throw th;
        }
    }

    public static /* synthetic */ Object c(m3.g gVar, Object obj, Object obj2, u3.p pVar, m3.d dVar, int i5, Object obj3) {
        if ((i5 & 4) != 0) {
            obj2 = k0.g(gVar);
        }
        return b(gVar, obj, obj2, pVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f4.d d(f4.d dVar, m3.g gVar) {
        return ((dVar instanceof v) || (dVar instanceof o)) ? dVar : new y(dVar, gVar);
    }
}
