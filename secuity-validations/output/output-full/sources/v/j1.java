package v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f3237d;

    /* renamed from: e, reason: collision with root package name */
    public static final j1 f3238e;

    /* renamed from: f, reason: collision with root package name */
    public static final j1 f3239f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j1[] f3240g;

    /* JADX INFO: Fake field, exist only in values array */
    j1 EF0;

    static {
        j1 j1Var = new j1("Invalid", 0);
        j1 j1Var2 = new j1("Cancelled", 1);
        f3237d = j1Var2;
        j1 j1Var3 = new j1("InitialPending", 2);
        j1 j1Var4 = new j1("RecomposePending", 3);
        j1 j1Var5 = new j1("Recomposing", 4);
        f3238e = j1Var5;
        j1 j1Var6 = new j1("ApplyPending", 5);
        f3239f = j1Var6;
        f3240g = new j1[]{j1Var, j1Var2, j1Var3, j1Var4, j1Var5, j1Var6, new j1("Applied", 6)};
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) f3240g.clone();
    }
}
