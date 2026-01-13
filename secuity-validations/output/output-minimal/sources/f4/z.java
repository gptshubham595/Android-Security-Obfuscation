package f4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: m, reason: collision with root package name */
    public static final z f2266m = new z("START", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final z f2267n = new z("STOP", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final z f2268o = new z("STOP_AND_RESET_REPLAY_CACHE", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ z[] f2269p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f2270q;

    static {
        z[] zVarArrA = a();
        f2269p = zVarArrA;
        f2270q = p3.b.a(zVarArrA);
    }

    private z(String str, int i5) {
    }

    private static final /* synthetic */ z[] a() {
        return new z[]{f2266m, f2267n, f2268o};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f2269p.clone();
    }
}
