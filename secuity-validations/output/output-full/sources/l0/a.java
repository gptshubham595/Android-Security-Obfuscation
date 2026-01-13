package l0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f1878d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f1879e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f1880f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f1881g;

    static {
        a aVar = new a("None", 0);
        f1878d = aVar;
        a aVar2 = new a("Cancelled", 1);
        f1879e = aVar2;
        a aVar3 = new a("Redirected", 2);
        f1880f = aVar3;
        f1881g = new a[]{aVar, aVar2, aVar3, new a("RedirectCancelled", 3)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f1881g.clone();
    }
}
