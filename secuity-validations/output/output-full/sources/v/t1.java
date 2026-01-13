package v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t1 {

    /* renamed from: d, reason: collision with root package name */
    public static final t1 f3357d;

    /* renamed from: e, reason: collision with root package name */
    public static final t1 f3358e;

    /* renamed from: f, reason: collision with root package name */
    public static final t1 f3359f;

    /* renamed from: g, reason: collision with root package name */
    public static final t1 f3360g;

    /* renamed from: h, reason: collision with root package name */
    public static final t1 f3361h;

    /* renamed from: i, reason: collision with root package name */
    public static final t1 f3362i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ t1[] f3363j;

    static {
        t1 t1Var = new t1("ShutDown", 0);
        f3357d = t1Var;
        t1 t1Var2 = new t1("ShuttingDown", 1);
        f3358e = t1Var2;
        t1 t1Var3 = new t1("Inactive", 2);
        f3359f = t1Var3;
        t1 t1Var4 = new t1("InactivePendingWork", 3);
        f3360g = t1Var4;
        t1 t1Var5 = new t1("Idle", 4);
        f3361h = t1Var5;
        t1 t1Var6 = new t1("PendingWork", 5);
        f3362i = t1Var6;
        f3363j = new t1[]{t1Var, t1Var2, t1Var3, t1Var4, t1Var5, t1Var6};
    }

    public static t1 valueOf(String str) {
        return (t1) Enum.valueOf(t1.class, str);
    }

    public static t1[] values() {
        return (t1[]) f3363j.clone();
    }
}
