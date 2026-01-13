package z3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f4059d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f4060e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f4061f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ u[] f4062g;

    static {
        u uVar = new u("START", 0);
        f4059d = uVar;
        u uVar2 = new u("STOP", 1);
        f4060e = uVar2;
        u uVar3 = new u("STOP_AND_RESET_REPLAY_CACHE", 2);
        f4061f = uVar3;
        f4062g = new u[]{uVar, uVar2, uVar3};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f4062g.clone();
    }
}
