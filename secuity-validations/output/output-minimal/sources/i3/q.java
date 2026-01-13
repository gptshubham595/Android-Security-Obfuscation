package i3;

import i3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q {
    public static final Object a(Throwable th) {
        v3.n.e(th, "exception");
        return new p.b(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof p.b) {
            throw ((p.b) obj).f2819m;
        }
    }
}
