package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d2 {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f336d;

    /* renamed from: e, reason: collision with root package name */
    public static final d2 f337e;

    /* renamed from: f, reason: collision with root package name */
    public static final d2 f338f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d2[] f339g;

    static {
        d2 d2Var = new d2("ContinueTraversal", 0);
        f336d = d2Var;
        d2 d2Var2 = new d2("SkipSubtreeAndContinueTraversal", 1);
        f337e = d2Var2;
        d2 d2Var3 = new d2("CancelTraversal", 2);
        f338f = d2Var3;
        f339g = new d2[]{d2Var, d2Var2, d2Var3};
    }

    public static d2 valueOf(String str) {
        return (d2) Enum.valueOf(d2.class, str);
    }

    public static d2[] values() {
        return (d2[]) f339g.clone();
    }
}
