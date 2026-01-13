package v0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f3477d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f3478e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f3479f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f3480g;

    static {
        f fVar = new f("Initial", 0);
        f3477d = fVar;
        f fVar2 = new f("Main", 1);
        f3478e = fVar2;
        f fVar3 = new f("Final", 2);
        f3479f = fVar3;
        f3480g = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f3480g.clone();
    }
}
