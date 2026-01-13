package r0;

import p0.b1;
import p0.m1;
import p0.o0;
import p0.y0;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface f extends y1.d {

    /* renamed from: j, reason: collision with root package name */
    public static final a f4373j = a.f4374a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f4374a = new a();

        /* renamed from: b, reason: collision with root package name */
        private static final int f4375b = androidx.compose.ui.graphics.c.f254a.B();

        /* renamed from: c, reason: collision with root package name */
        private static final int f4376c = b1.f4001a.a();

        private a() {
        }

        public final int a() {
            return f4375b;
        }

        public final int b() {
            return f4376c;
        }
    }

    static /* synthetic */ void O0(f fVar, long j5, long j6, long j7, float f5, g gVar, y0 y0Var, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jC = (i6 & 2) != 0 ? o0.f.f3816b.c() : j6;
        fVar.E(j5, jC, (i6 & 4) != 0 ? fVar.P0(fVar.m(), jC) : j7, (i6 & 8) != 0 ? 1.0f : f5, (i6 & 16) != 0 ? j.f4378a : gVar, (i6 & 32) != 0 ? null : y0Var, (i6 & 64) != 0 ? f4373j.a() : i5);
    }

    private default long P0(long j5, long j6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) - Float.intBitsToFloat((int) (j6 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) - Float.intBitsToFloat((int) (j6 & 4294967295L));
        return o0.k.d((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
    }

    static /* synthetic */ void l0(f fVar, o0 o0Var, long j5, long j6, float f5, g gVar, y0 y0Var, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jC = (i6 & 2) != 0 ? o0.f.f3816b.c() : j5;
        fVar.e0(o0Var, jC, (i6 & 4) != 0 ? fVar.P0(fVar.m(), jC) : j6, (i6 & 8) != 0 ? 1.0f : f5, (i6 & 16) != 0 ? j.f4378a : gVar, (i6 & 32) != 0 ? null : y0Var, (i6 & 64) != 0 ? f4373j.a() : i5);
    }

    void D0(long j5, long j6, long j7, long j8, g gVar, float f5, y0 y0Var, int i5);

    void E(long j5, long j6, long j7, float f5, g gVar, y0 y0Var, int i5);

    void H(m1 m1Var, o0 o0Var, float f5, g gVar, y0 y0Var, int i5);

    void H0(o0 o0Var, long j5, long j6, long j7, float f5, g gVar, y0 y0Var, int i5);

    void R0(m1 m1Var, long j5, float f5, g gVar, y0 y0Var, int i5);

    d a0();

    void e0(o0 o0Var, long j5, long j6, float f5, g gVar, y0 y0Var, int i5);

    s getLayoutDirection();

    default long m() {
        return a0().m();
    }
}
