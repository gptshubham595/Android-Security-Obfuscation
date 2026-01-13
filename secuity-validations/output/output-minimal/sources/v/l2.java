package v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l2 {

    /* renamed from: m, reason: collision with root package name */
    public static final l2 f5370m = new l2("Invalid", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final l2 f5371n = new l2("Cancelled", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final l2 f5372o = new l2("InitialPending", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final l2 f5373p = new l2("RecomposePending", 3);

    /* renamed from: q, reason: collision with root package name */
    public static final l2 f5374q = new l2("Recomposing", 4);

    /* renamed from: r, reason: collision with root package name */
    public static final l2 f5375r = new l2("ApplyPending", 5);

    /* renamed from: s, reason: collision with root package name */
    public static final l2 f5376s = new l2("Applied", 6);

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ l2[] f5377t;

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ p3.a f5378u;

    static {
        l2[] l2VarArrA = a();
        f5377t = l2VarArrA;
        f5378u = p3.b.a(l2VarArrA);
    }

    private l2(String str, int i5) {
    }

    private static final /* synthetic */ l2[] a() {
        return new l2[]{f5370m, f5371n, f5372o, f5373p, f5374q, f5375r, f5376s};
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) f5377t.clone();
    }
}
