package v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: m, reason: collision with root package name */
    public static final g1 f5281m = new g1("IGNORED", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final g1 f5282n = new g1("SCHEDULED", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final g1 f5283o = new g1("DEFERRED", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final g1 f5284p = new g1("IMMINENT", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ g1[] f5285q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ p3.a f5286r;

    static {
        g1[] g1VarArrA = a();
        f5285q = g1VarArrA;
        f5286r = p3.b.a(g1VarArrA);
    }

    private g1(String str, int i5) {
    }

    private static final /* synthetic */ g1[] a() {
        return new g1[]{f5281m, f5282n, f5283o, f5284p};
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) f5285q.clone();
    }
}
