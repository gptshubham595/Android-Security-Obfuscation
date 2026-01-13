package n3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: m, reason: collision with root package name */
    public static final a f3786m = new a("COROUTINE_SUSPENDED", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final a f3787n = new a("UNDECIDED", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final a f3788o = new a("RESUMED", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ a[] f3789p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f3790q;

    static {
        a[] aVarArrA = a();
        f3789p = aVarArrA;
        f3790q = p3.b.a(aVarArrA);
    }

    private a(String str, int i5) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f3786m, f3787n, f3788o};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f3789p.clone();
    }
}
