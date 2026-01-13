package d1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: m, reason: collision with root package name */
    public static final y f1853m = new y("LookaheadMeasurement", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final y f1854n = new y("LookaheadPlacement", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final y f1855o = new y("Measurement", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final y f1856p = new y("Placement", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ y[] f1857q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ p3.a f1858r;

    static {
        y[] yVarArrA = a();
        f1857q = yVarArrA;
        f1858r = p3.b.a(yVarArrA);
    }

    private y(String str, int i5) {
    }

    private static final /* synthetic */ y[] a() {
        return new y[]{f1853m, f1854n, f1855o, f1856p};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f1857q.clone();
    }
}
