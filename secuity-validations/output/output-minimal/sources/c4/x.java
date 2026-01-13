package c4;

import i3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class x {
    public static final Object a(Object obj, m3.d dVar) {
        if (!(obj instanceof v)) {
            return i3.p.a(obj);
        }
        p.a aVar = i3.p.f2818m;
        return i3.p.a(i3.q.a(((v) obj).f1500a));
    }

    public static final Object b(Object obj) {
        Throwable thB = i3.p.b(obj);
        return thB == null ? obj : new v(thB, false, 2, null);
    }

    public static final Object c(Object obj, k kVar) {
        Throwable thB = i3.p.b(obj);
        return thB == null ? obj : new v(thB, false, 2, null);
    }
}
