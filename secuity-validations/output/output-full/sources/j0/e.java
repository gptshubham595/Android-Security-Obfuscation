package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f1790d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f1791e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e[] f1792f;

    static {
        e eVar = new e("VIEW_APPEAR", 0);
        f1790d = eVar;
        e eVar2 = new e("VIEW_DISAPPEAR", 1);
        f1791e = eVar2;
        f1792f = new e[]{eVar, eVar2};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f1792f.clone();
    }
}
