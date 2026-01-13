package w3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f3706d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f3707e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f3708f;

    /* renamed from: g, reason: collision with root package name */
    public static final t f3709g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ t[] f3710h;

    static {
        t tVar = new t("DEFAULT", 0);
        f3706d = tVar;
        t tVar2 = new t("LAZY", 1);
        f3707e = tVar2;
        t tVar3 = new t("ATOMIC", 2);
        f3708f = tVar3;
        t tVar4 = new t("UNDISPATCHED", 3);
        f3709g = tVar4;
        f3710h = new t[]{tVar, tVar2, tVar3, tVar4};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f3710h.clone();
    }
}
