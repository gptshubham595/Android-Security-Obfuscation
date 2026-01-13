package d4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f1071d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f1072e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f1073f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f1074g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f1075h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b[] f1076i;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f1071d = bVar;
        b bVar2 = new b("BLOCKING", 1);
        f1072e = bVar2;
        b bVar3 = new b("PARKING", 2);
        f1073f = bVar3;
        b bVar4 = new b("DORMANT", 3);
        f1074g = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        f1075h = bVar5;
        f1076i = new b[]{bVar, bVar2, bVar3, bVar4, bVar5};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f1076i.clone();
    }
}
