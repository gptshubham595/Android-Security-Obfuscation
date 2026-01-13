package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f515d;

    /* renamed from: e, reason: collision with root package name */
    public static final t0 f516e;

    /* renamed from: f, reason: collision with root package name */
    public static final t0 f517f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t0[] f518g;

    static {
        t0 t0Var = new t0("IsPlacedInLookahead", 0);
        f515d = t0Var;
        t0 t0Var2 = new t0("IsPlacedInApproach", 1);
        f516e = t0Var2;
        t0 t0Var3 = new t0("IsNotPlaced", 2);
        f517f = t0Var3;
        f518g = new t0[]{t0Var, t0Var2, t0Var3};
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) f518g.clone();
    }
}
