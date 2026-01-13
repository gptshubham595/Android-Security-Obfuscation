package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final long[] f2688a = {-9187201950435737345L, -1};

    /* renamed from: b, reason: collision with root package name */
    private static final m0 f2689b = new m0(0);

    public static final int a(int i5) {
        if (i5 == 7) {
            return 6;
        }
        return i5 - (i5 / 8);
    }

    public static final m0 b() {
        return new m0(0, 1, null);
    }

    public static final int c(int i5) {
        if (i5 == 0) {
            return 6;
        }
        return (i5 * 2) + 1;
    }

    public static final int d(int i5) {
        if (i5 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i5);
        }
        return 0;
    }

    public static final int e(int i5) {
        if (i5 == 7) {
            return 8;
        }
        return i5 + ((i5 - 1) / 7);
    }
}
