package m1;

import p3.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: m, reason: collision with root package name */
    public static final a f3525m = new a("On", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final a f3526n = new a("Off", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final a f3527o = new a("Indeterminate", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ a[] f3528p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ p3.a f3529q;

    static {
        a[] aVarArrA = a();
        f3528p = aVarArrA;
        f3529q = b.a(aVarArrA);
    }

    private a(String str, int i5) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f3525m, f3526n, f3527o};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f3528p.clone();
    }
}
