package i4;

import h4.i;
import i3.p;
import i3.q;
import i3.x;
import m3.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {
    private static final void a(d dVar, Throwable th) throws Throwable {
        p.a aVar = p.f2818m;
        dVar.v(p.a(q.a(th)));
        throw th;
    }

    public static final void b(d dVar, d dVar2) throws Throwable {
        try {
            d dVarC = n3.b.c(dVar);
            p.a aVar = p.f2818m;
            i.b(dVarC, p.a(x.f2830a));
        } catch (Throwable th) {
            a(dVar2, th);
        }
    }

    public static final void c(u3.p pVar, Object obj, d dVar) {
        try {
            d dVarC = n3.b.c(n3.b.a(pVar, obj, dVar));
            p.a aVar = p.f2818m;
            i.b(dVarC, p.a(x.f2830a));
        } catch (Throwable th) {
            a(dVar, th);
        }
    }
}
