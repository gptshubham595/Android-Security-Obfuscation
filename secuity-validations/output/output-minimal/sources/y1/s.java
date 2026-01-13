package y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: m, reason: collision with root package name */
    public static final s f6144m = new s("Ltr", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final s f6145n = new s("Rtl", 1);

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ s[] f6146o;

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ p3.a f6147p;

    static {
        s[] sVarArrA = a();
        f6146o = sVarArrA;
        f6147p = p3.b.a(sVarArrA);
    }

    private s(String str, int i5) {
    }

    private static final /* synthetic */ s[] a() {
        return new s[]{f6144m, f6145n};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f6146o.clone();
    }
}
