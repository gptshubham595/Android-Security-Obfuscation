package l0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f1916d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f1917e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f1918f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f1919g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l[] f1920h;

    static {
        l lVar = new l("Active", 0);
        f1916d = lVar;
        l lVar2 = new l("ActiveParent", 1);
        f1917e = lVar2;
        l lVar3 = new l("Captured", 2);
        f1918f = lVar3;
        l lVar4 = new l("Inactive", 3);
        f1919g = lVar4;
        f1920h = new l[]{lVar, lVar2, lVar3, lVar4};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f1920h.clone();
    }
}
