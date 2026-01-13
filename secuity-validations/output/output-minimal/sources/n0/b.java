package n0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: m, reason: collision with root package name */
    public static final b f3551m = new b("None", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final b f3552n = new b("Cancelled", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final b f3553o = new b("Redirected", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final b f3554p = new b("RedirectCancelled", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ b[] f3555q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ p3.a f3556r;

    static {
        b[] bVarArrA = a();
        f3555q = bVarArrA;
        f3556r = p3.b.a(bVarArrA);
    }

    private b(String str, int i5) {
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{f3551m, f3552n, f3553o, f3554p};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f3555q.clone();
    }
}
