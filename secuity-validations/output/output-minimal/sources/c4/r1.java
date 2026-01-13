package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class r1 {

    /* renamed from: a, reason: collision with root package name */
    private static final h4.d0 f1482a = new h4.d0("COMPLETING_ALREADY");

    /* renamed from: b, reason: collision with root package name */
    public static final h4.d0 f1483b = new h4.d0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c, reason: collision with root package name */
    private static final h4.d0 f1484c = new h4.d0("COMPLETING_RETRY");

    /* renamed from: d, reason: collision with root package name */
    private static final h4.d0 f1485d = new h4.d0("TOO_LATE_TO_CANCEL");

    /* renamed from: e, reason: collision with root package name */
    private static final h4.d0 f1486e = new h4.d0("SEALED");

    /* renamed from: f, reason: collision with root package name */
    private static final v0 f1487f = new v0(false);

    /* renamed from: g, reason: collision with root package name */
    private static final v0 f1488g = new v0(true);

    public static final Object g(Object obj) {
        return obj instanceof g1 ? new h1((g1) obj) : obj;
    }

    public static final Object h(Object obj) {
        g1 g1Var;
        h1 h1Var = obj instanceof h1 ? (h1) obj : null;
        return (h1Var == null || (g1Var = h1Var.f1431a) == null) ? obj : g1Var;
    }
}
