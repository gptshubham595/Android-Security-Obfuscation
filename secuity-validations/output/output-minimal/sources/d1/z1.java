package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class z1 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1885a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final long f1886b = a2.b(0, 0, 0, 0, 14, null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private final long d(int i5, int i6) {
            return (i5 & 32767) << (i6 * 15);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int e(long j5, int i5) {
            return ((int) (j5 >> (i5 * 15))) & 32767;
        }

        public final long b() {
            return z1.f1886b;
        }

        public final long c(int i5, int i6, int i7, int i8, boolean z4) {
            return d(i6, 1) | d(i5, 0) | d(i7, 2) | d(i8, 3) | (z4 ? Long.MIN_VALUE : 0L);
        }

        private a() {
        }
    }

    public static final int b(long j5, y1.s sVar) {
        return (!i(j5) || sVar == y1.s.f6144m) ? g(j5) : f(j5);
    }

    public static final int c(long j5, y1.s sVar) {
        return (!i(j5) || sVar == y1.s.f6144m) ? f(j5) : g(j5);
    }

    public static final int e(long j5) {
        return f1885a.e(j5, 3);
    }

    public static final int f(long j5) {
        return f1885a.e(j5, 2);
    }

    public static final int g(long j5) {
        return f1885a.e(j5, 0);
    }

    public static final int h(long j5) {
        return f1885a.e(j5, 1);
    }

    public static final boolean i(long j5) {
        return (j5 & Long.MIN_VALUE) != 0;
    }

    public static long d(long j5) {
        return j5;
    }
}
