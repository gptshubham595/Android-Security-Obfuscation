package i3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: m, reason: collision with root package name */
    public static final k f2811m = new k("SYNCHRONIZED", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final k f2812n = new k("PUBLICATION", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final k f2813o = new k("NONE", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ k[] f2814p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f2815q;

    static {
        k[] kVarArrA = a();
        f2814p = kVarArrA;
        f2815q = p3.b.a(kVarArrA);
    }

    private k(String str, int i5) {
    }

    private static final /* synthetic */ k[] a() {
        return new k[]{f2811m, f2812n, f2813o};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f2814p.clone();
    }
}
