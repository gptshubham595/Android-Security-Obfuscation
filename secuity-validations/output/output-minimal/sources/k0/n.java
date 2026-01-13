package k0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class n {

    /* renamed from: m, reason: collision with root package name */
    public static final n f3065m = new n("VIEW_APPEAR", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final n f3066n = new n("VIEW_DISAPPEAR", 1);

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ n[] f3067o;

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ p3.a f3068p;

    static {
        n[] nVarArrA = a();
        f3067o = nVarArrA;
        f3068p = p3.b.a(nVarArrA);
    }

    private n(String str, int i5) {
    }

    private static final /* synthetic */ n[] a() {
        return new n[]{f3065m, f3066n};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f3067o.clone();
    }
}
