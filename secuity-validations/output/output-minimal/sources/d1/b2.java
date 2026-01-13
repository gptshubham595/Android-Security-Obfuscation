package d1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b2 {

    /* renamed from: m, reason: collision with root package name */
    public static final b2 f1603m = new b2("ContinueTraversal", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final b2 f1604n = new b2("SkipSubtreeAndContinueTraversal", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final b2 f1605o = new b2("CancelTraversal", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ b2[] f1606p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f1607q;

    static {
        b2[] b2VarArrA = a();
        f1606p = b2VarArrA;
        f1607q = p3.b.a(b2VarArrA);
    }

    private b2(String str, int i5) {
    }

    private static final /* synthetic */ b2[] a() {
        return new b2[]{f1603m, f1604n, f1605o};
    }

    public static b2 valueOf(String str) {
        return (b2) Enum.valueOf(b2.class, str);
    }

    public static b2[] values() {
        return (b2[]) f1606p.clone();
    }
}
