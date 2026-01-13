package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    private static final h4.d0 f2195a = new h4.d0("NONE");

    /* renamed from: b, reason: collision with root package name */
    private static final h4.d0 f2196b = new h4.d0("PENDING");

    public static final s a(Object obj) {
        if (obj == null) {
            obj = g4.p.f2351a;
        }
        return new g0(obj);
    }

    public static final c d(f0 f0Var, m3.g gVar, int i5, e4.a aVar) {
        return (((i5 < 0 || i5 >= 2) && i5 != -2) || aVar != e4.a.f1941n) ? x.c(f0Var, gVar, i5, aVar) : f0Var;
    }
}
