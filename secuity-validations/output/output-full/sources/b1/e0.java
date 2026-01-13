package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f342d;

    /* renamed from: e, reason: collision with root package name */
    public static final e0 f343e;

    /* renamed from: f, reason: collision with root package name */
    public static final e0 f344f;

    /* renamed from: g, reason: collision with root package name */
    public static final e0 f345g;

    /* renamed from: h, reason: collision with root package name */
    public static final e0 f346h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ e0[] f347i;

    static {
        e0 e0Var = new e0("Measuring", 0);
        f342d = e0Var;
        e0 e0Var2 = new e0("LookaheadMeasuring", 1);
        f343e = e0Var2;
        e0 e0Var3 = new e0("LayingOut", 2);
        f344f = e0Var3;
        e0 e0Var4 = new e0("LookaheadLayingOut", 3);
        f345g = e0Var4;
        e0 e0Var5 = new e0("Idle", 4);
        f346h = e0Var5;
        f347i = new e0[]{e0Var, e0Var2, e0Var3, e0Var4, e0Var5};
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) f347i.clone();
    }
}
