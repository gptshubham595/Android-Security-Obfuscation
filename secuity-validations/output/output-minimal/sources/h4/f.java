package h4;

import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {
    public static final void a(m3.g gVar, Throwable th) {
        Iterator it = e.a().iterator();
        while (it.hasNext()) {
            try {
                ((c4.e0) it.next()).n(gVar, th);
            } catch (Throwable th2) {
                e.b(c4.f0.b(th, th2));
            }
        }
        try {
            i3.c.a(th, new g(gVar));
        } catch (Throwable unused) {
        }
        e.b(th);
    }
}
