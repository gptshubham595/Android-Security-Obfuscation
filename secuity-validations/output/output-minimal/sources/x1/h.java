package x1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: m, reason: collision with root package name */
    public static final h f6044m = new h("Ltr", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final h f6045n = new h("Rtl", 1);

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ h[] f6046o;

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ p3.a f6047p;

    static {
        h[] hVarArrA = a();
        f6046o = hVarArrA;
        f6047p = p3.b.a(hVarArrA);
    }

    private h(String str, int i5) {
    }

    private static final /* synthetic */ h[] a() {
        return new h[]{f6044m, f6045n};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f6046o.clone();
    }
}
