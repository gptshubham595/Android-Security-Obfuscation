package e4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: m, reason: collision with root package name */
    public static final a f1940m = new a("SUSPEND", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final a f1941n = new a("DROP_OLDEST", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final a f1942o = new a("DROP_LATEST", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ a[] f1943p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f1944q;

    static {
        a[] aVarArrA = a();
        f1943p = aVarArrA;
        f1944q = p3.b.a(aVarArrA);
    }

    private a(String str, int i5) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f1940m, f1941n, f1942o};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f1943p.clone();
    }
}
