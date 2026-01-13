package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f216d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f217e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f218f;

    /* renamed from: g, reason: collision with root package name */
    public static final p f219g;

    /* renamed from: h, reason: collision with root package name */
    public static final p f220h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ p[] f221i;

    static {
        p pVar = new p("DESTROYED", 0);
        f216d = pVar;
        p pVar2 = new p("INITIALIZED", 1);
        f217e = pVar2;
        p pVar3 = new p("CREATED", 2);
        f218f = pVar3;
        p pVar4 = new p("STARTED", 3);
        f219g = pVar4;
        p pVar5 = new p("RESUMED", 4);
        f220h = pVar5;
        f221i = new p[]{pVar, pVar2, pVar3, pVar4, pVar5};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f221i.clone();
    }
}
