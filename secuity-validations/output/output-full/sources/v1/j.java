package v1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f3538d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f3539e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j[] f3540f;

    static {
        j jVar = new j("Ltr", 0);
        f3538d = jVar;
        j jVar2 = new j("Rtl", 1);
        f3539e = jVar2;
        f3540f = new j[]{jVar, jVar2};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f3540f.clone();
    }
}
