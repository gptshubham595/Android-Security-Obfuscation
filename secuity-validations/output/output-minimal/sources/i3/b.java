package i3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: m, reason: collision with root package name */
    public static final b f2805m = new b("WARNING", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final b f2806n = new b("ERROR", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final b f2807o = new b("HIDDEN", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ b[] f2808p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f2809q;

    static {
        b[] bVarArrA = a();
        f2808p = bVarArrA;
        f2809q = p3.b.a(bVarArrA);
    }

    private b(String str, int i5) {
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{f2805m, f2806n, f2807o};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f2808p.clone();
    }
}
