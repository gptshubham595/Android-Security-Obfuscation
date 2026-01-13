package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b0 {
    public static final a0 b(Object obj) {
        if (obj == a.f2454a) {
            throw new IllegalStateException("Does not contain segment");
        }
        v3.n.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (a0) obj;
    }

    public static final boolean c(Object obj) {
        return obj == a.f2454a;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
