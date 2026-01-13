package x2;

import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i {
    public static final k0 a(l0.c cVar, z3.b bVar, w2.a aVar) {
        n.e(cVar, "factory");
        n.e(bVar, "modelClass");
        n.e(aVar, "extras");
        try {
            try {
                return cVar.b(bVar, aVar);
            } catch (AbstractMethodError unused) {
                return cVar.a(t3.a.a(bVar));
            }
        } catch (AbstractMethodError unused2) {
            return cVar.c(t3.a.a(bVar), aVar);
        }
    }
}
