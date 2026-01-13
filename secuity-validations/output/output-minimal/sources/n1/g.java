package n1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class g {

    /* renamed from: m, reason: collision with root package name */
    public static final g f3614m = new g("Paragraph", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final g f3615n = new g("Span", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final g f3616o = new g("VerbatimTts", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final g f3617p = new g("Url", 3);

    /* renamed from: q, reason: collision with root package name */
    public static final g f3618q = new g("Link", 4);

    /* renamed from: r, reason: collision with root package name */
    public static final g f3619r = new g("Clickable", 5);

    /* renamed from: s, reason: collision with root package name */
    public static final g f3620s = new g("String", 6);

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ g[] f3621t;

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ p3.a f3622u;

    static {
        g[] gVarArrA = a();
        f3621t = gVarArrA;
        f3622u = p3.b.a(gVarArrA);
    }

    private g(String str, int i5) {
    }

    private static final /* synthetic */ g[] a() {
        return new g[]{f3614m, f3615n, f3616o, f3617p, f3618q, f3619r, f3620s};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f3621t.clone();
    }
}
