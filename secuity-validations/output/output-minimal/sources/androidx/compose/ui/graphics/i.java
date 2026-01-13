package androidx.compose.ui.graphics;

import p0.y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final a f301a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final long f302b = y1.a(0.5f, 0.5f);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return i.f302b;
        }

        private a() {
        }
    }

    public static final boolean c(long j5, long j6) {
        return j5 == j6;
    }

    public static final float d(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public static final float e(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static int f(long j5) {
        return Long.hashCode(j5);
    }

    public static String g(long j5) {
        return "TransformOrigin(packedValue=" + j5 + ')';
    }

    public static long b(long j5) {
        return j5;
    }
}
