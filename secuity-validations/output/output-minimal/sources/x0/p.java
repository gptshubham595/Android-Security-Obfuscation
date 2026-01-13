package x0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: m, reason: collision with root package name */
    public static final p f5933m = new p("Initial", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final p f5934n = new p("Main", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final p f5935o = new p("Final", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ p[] f5936p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f5937q;

    static {
        p[] pVarArrA = a();
        f5936p = pVarArrA;
        f5937q = p3.b.a(pVarArrA);
    }

    private p(String str, int i5) {
    }

    private static final /* synthetic */ p[] a() {
        return new p[]{f5933m, f5934n, f5935o};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f5936p.clone();
    }
}
