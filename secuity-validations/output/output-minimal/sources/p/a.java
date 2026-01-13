package p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0076a f3944a = new C0076a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final long f3945b = b(Float.NaN, Float.NaN);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: p.a$a, reason: collision with other inner class name */
    public static final class C0076a {
        public /* synthetic */ C0076a(v3.h hVar) {
            this();
        }

        public final long a() {
            return a.f3945b;
        }

        private C0076a() {
        }
    }

    public static long b(float f5, float f6) {
        return c((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
    }

    public static long d(y1.d dVar) {
        return b(dVar.getDensity(), dVar.J());
    }

    public static final boolean e(long j5, long j6) {
        return j5 == j6;
    }

    public static final float f(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public static final float g(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static String h(long j5) {
        return "InlineDensity(density=" + f(j5) + ", fontScale=" + g(j5) + ')';
    }

    private static long c(long j5) {
        return j5;
    }
}
