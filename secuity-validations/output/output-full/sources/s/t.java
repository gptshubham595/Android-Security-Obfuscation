package s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f2813d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f2814e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f2815f;

    /* renamed from: g, reason: collision with root package name */
    public static final t f2816g;

    /* renamed from: h, reason: collision with root package name */
    public static final t f2817h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ t[] f2818i;

    static {
        t tVar = new t("TopBar", 0);
        f2813d = tVar;
        t tVar2 = new t("MainContent", 1);
        f2814e = tVar2;
        t tVar3 = new t("Snackbar", 2);
        f2815f = tVar3;
        t tVar4 = new t("Fab", 3);
        f2816g = tVar4;
        t tVar5 = new t("BottomBar", 4);
        f2817h = tVar5;
        f2818i = new t[]{tVar, tVar2, tVar3, tVar4, tVar5};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f2818i.clone();
    }
}
