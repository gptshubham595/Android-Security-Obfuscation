package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0075a f3810a = new C0075a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final long f3811b = b(0);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: o0.a$a, reason: collision with other inner class name */
    public static final class C0075a {
        public /* synthetic */ C0075a(v3.h hVar) {
            this();
        }

        public final long a() {
            return a.f3811b;
        }

        private C0075a() {
        }
    }

    public static final boolean c(long j5, long j6) {
        return j5 == j6;
    }

    public static int d(long j5) {
        return Long.hashCode(j5);
    }

    public static String e(long j5) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        if (Float.intBitsToFloat(i5) == Float.intBitsToFloat(i6)) {
            return "CornerRadius.circular(" + c.a(Float.intBitsToFloat(i5), 1) + ')';
        }
        return "CornerRadius.elliptical(" + c.a(Float.intBitsToFloat(i5), 1) + ", " + c.a(Float.intBitsToFloat(i6), 1) + ')';
    }

    public static long b(long j5) {
        return j5;
    }
}
