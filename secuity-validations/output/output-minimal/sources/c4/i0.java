package c4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: m, reason: collision with root package name */
    public static final i0 f1433m = new i0("DEFAULT", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final i0 f1434n = new i0("LAZY", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final i0 f1435o = new i0("ATOMIC", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final i0 f1436p = new i0("UNDISPATCHED", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ i0[] f1437q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ p3.a f1438r;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1439a;

        static {
            int[] iArr = new int[i0.values().length];
            try {
                iArr[i0.f1433m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i0.f1435o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i0.f1436p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i0.f1434n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1439a = iArr;
        }
    }

    static {
        i0[] i0VarArrA = a();
        f1437q = i0VarArrA;
        f1438r = p3.b.a(i0VarArrA);
    }

    private i0(String str, int i5) {
    }

    private static final /* synthetic */ i0[] a() {
        return new i0[]{f1433m, f1434n, f1435o, f1436p};
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f1437q.clone();
    }

    public final void b(u3.p pVar, Object obj, m3.d dVar) {
        int i5 = a.f1439a[ordinal()];
        if (i5 == 1) {
            i4.a.c(pVar, obj, dVar);
            return;
        }
        if (i5 == 2) {
            m3.f.a(pVar, obj, dVar);
        } else if (i5 == 3) {
            i4.b.a(pVar, obj, dVar);
        } else if (i5 != 4) {
            throw new i3.l();
        }
    }

    public final boolean c() {
        return this == f1434n;
    }
}
