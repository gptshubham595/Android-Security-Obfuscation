package androidx.compose.ui.platform;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class x2 {

    /* renamed from: m, reason: collision with root package name */
    public static final x2 f918m = new x2("Shown", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final x2 f919n = new x2("Hidden", 1);

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ x2[] f920o;

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ p3.a f921p;

    static {
        x2[] x2VarArrA = a();
        f920o = x2VarArrA;
        f921p = p3.b.a(x2VarArrA);
    }

    private x2(String str, int i5) {
    }

    private static final /* synthetic */ x2[] a() {
        return new x2[]{f918m, f919n};
    }

    public static x2 valueOf(String str) {
        return (x2) Enum.valueOf(x2.class, str);
    }

    public static x2[] values() {
        return (x2[]) f920o.clone();
    }
}
