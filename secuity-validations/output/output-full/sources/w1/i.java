package w1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f3639d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f3640e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i[] f3641f;

    static {
        i iVar = new i("Ltr", 0);
        f3639d = iVar;
        i iVar2 = new i("Rtl", 1);
        f3640e = iVar2;
        f3641f = new i[]{iVar, iVar2};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f3641f.clone();
    }
}
