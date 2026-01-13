package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f527d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f528e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f529f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f530g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ u[] f531h;

    static {
        u uVar = new u("LookaheadMeasurement", 0);
        f527d = uVar;
        u uVar2 = new u("LookaheadPlacement", 1);
        f528e = uVar2;
        u uVar3 = new u("Measurement", 2);
        f529f = uVar3;
        u uVar4 = new u("Placement", 3);
        f530g = uVar4;
        f531h = new u[]{uVar, uVar2, uVar3, uVar4};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f531h.clone();
    }
}
