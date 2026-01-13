package v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f3281d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f3282e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f3283f;

    /* renamed from: g, reason: collision with root package name */
    public static final o0 f3284g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o0[] f3285h;

    static {
        o0 o0Var = new o0("IGNORED", 0);
        f3281d = o0Var;
        o0 o0Var2 = new o0("SCHEDULED", 1);
        f3282e = o0Var2;
        o0 o0Var3 = new o0("DEFERRED", 2);
        f3283f = o0Var3;
        o0 o0Var4 = new o0("IMMINENT", 3);
        f3284g = o0Var4;
        f3285h = new o0[]{o0Var, o0Var2, o0Var3, o0Var4};
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f3285h.clone();
    }
}
