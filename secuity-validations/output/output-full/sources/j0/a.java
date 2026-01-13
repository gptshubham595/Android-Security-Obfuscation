package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f1764d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f1765e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f1766f;

    static {
        a aVar = new a("SHOW_ORIGINAL", 0);
        f1764d = aVar;
        a aVar2 = new a("SHOW_TRANSLATED", 1);
        f1765e = aVar2;
        f1766f = new a[]{aVar, aVar2};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f1766f.clone();
    }
}
