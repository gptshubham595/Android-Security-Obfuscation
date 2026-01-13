package n0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o implements n {

    /* renamed from: m, reason: collision with root package name */
    public static final o f3564m = new o("Active", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final o f3565n = new o("ActiveParent", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final o f3566o = new o("Captured", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final o f3567p = new o("Inactive", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ o[] f3568q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ p3.a f3569r;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3570a;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.f3566o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.f3564m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.f3565n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o.f3567p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3570a = iArr;
        }
    }

    static {
        o[] oVarArrB = b();
        f3568q = oVarArrB;
        f3569r = p3.b.a(oVarArrB);
    }

    private o(String str, int i5) {
    }

    private static final /* synthetic */ o[] b() {
        return new o[]{f3564m, f3565n, f3566o, f3567p};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f3568q.clone();
    }

    @Override // n0.n
    public boolean a() {
        int i5 = a.f3570a[ordinal()];
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            return true;
        }
        if (i5 == 4) {
            return false;
        }
        throw new i3.l();
    }

    public boolean c() {
        int i5 = a.f3570a[ordinal()];
        if (i5 == 1 || i5 == 2) {
            return true;
        }
        if (i5 == 3 || i5 == 4) {
            return false;
        }
        throw new i3.l();
    }
}
