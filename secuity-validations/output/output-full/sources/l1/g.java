package l1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f1968d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f1969e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f1970f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f1971g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f1972h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f1973i;

    /* renamed from: j, reason: collision with root package name */
    public static final g f1974j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ g[] f1975k;

    static {
        g gVar = new g("Paragraph", 0);
        f1968d = gVar;
        g gVar2 = new g("Span", 1);
        f1969e = gVar2;
        g gVar3 = new g("VerbatimTts", 2);
        f1970f = gVar3;
        g gVar4 = new g("Url", 3);
        f1971g = gVar4;
        g gVar5 = new g("Link", 4);
        f1972h = gVar5;
        g gVar6 = new g("Clickable", 5);
        f1973i = gVar6;
        g gVar7 = new g("String", 6);
        f1974j = gVar7;
        f1975k = new g[]{gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f1975k.clone();
    }
}
