package s;

import p0.x0;
import p0.z0;
import v.h0;
import v.s2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final s2 f4520a = h0.j(a.f4522n);

    /* renamed from: b, reason: collision with root package name */
    private static final s2 f4521b = h0.j(b.f4523n);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f4522n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final s.b a() {
            return c.h(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final b f4523n = new b();

        b() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.TRUE;
        }
    }

    public static final long a(s.b bVar, long j5, float f5, v.l lVar, int i5) {
        if (v.v.L()) {
            v.v.U(-1610977682, i5, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:895)");
        }
        boolean zBooleanValue = ((Boolean) lVar.q(f4521b)).booleanValue();
        if (x0.l(j5, bVar.u()) && zBooleanValue) {
            j5 = i(bVar, f5);
        }
        if (v.v.L()) {
            v.v.T();
        }
        return j5;
    }

    public static final long b(s.b bVar, long j5) {
        return x0.l(j5, bVar.q()) ? bVar.i() : x0.l(j5, bVar.s()) ? bVar.k() : x0.l(j5, bVar.D()) ? bVar.o() : x0.l(j5, bVar.a()) ? bVar.f() : x0.l(j5, bVar.b()) ? bVar.g() : x0.l(j5, bVar.r()) ? bVar.j() : x0.l(j5, bVar.t()) ? bVar.l() : x0.l(j5, bVar.E()) ? bVar.p() : x0.l(j5, bVar.c()) ? bVar.h() : x0.l(j5, bVar.e()) ? bVar.d() : x0.l(j5, bVar.u()) ? bVar.m() : x0.l(j5, bVar.C()) ? bVar.n() : x0.l(j5, bVar.v()) ? bVar.m() : x0.l(j5, bVar.w()) ? bVar.m() : x0.l(j5, bVar.x()) ? bVar.m() : x0.l(j5, bVar.y()) ? bVar.m() : x0.l(j5, bVar.z()) ? bVar.m() : x0.l(j5, bVar.A()) ? bVar.m() : x0.f4075b.e();
    }

    public static final long c(long j5, v.l lVar, int i5) {
        if (v.v.L()) {
            v.v.U(509589638, i5, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:878)");
        }
        lVar.M(-1680936624);
        long jB = b(j.f4544a.a(lVar, 6), j5);
        if (jB == 16) {
            jB = ((x0) lVar.q(f.a())).t();
        }
        lVar.z();
        if (v.v.L()) {
            v.v.T();
        }
        return jB;
    }

    public static final s.b d(long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40) {
        return new s.b(j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j40, j35, j36, j37, j38, j39, null);
    }

    public static /* synthetic */ s.b e(long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, int i5, int i6, Object obj) {
        long jT = (i5 & 1) != 0 ? u.a.f4898a.t() : j5;
        long j41 = (i5 & 2) != 0 ? u.a.f4898a.j() : j6;
        long jU = (i5 & 4) != 0 ? u.a.f4898a.u() : j7;
        long jK = (i5 & 8) != 0 ? u.a.f4898a.k() : j8;
        long jE = (i5 & 16) != 0 ? u.a.f4898a.e() : j9;
        long jW = (i5 & 32) != 0 ? u.a.f4898a.w() : j10;
        long jL = (i5 & 64) != 0 ? u.a.f4898a.l() : j11;
        long jX = (i5 & 128) != 0 ? u.a.f4898a.x() : j12;
        long j42 = jT;
        long jM = (i5 & 256) != 0 ? u.a.f4898a.m() : j13;
        long jH = (i5 & 512) != 0 ? u.a.f4898a.H() : j14;
        long jP = (i5 & 1024) != 0 ? u.a.f4898a.p() : j15;
        long jI = (i5 & 2048) != 0 ? u.a.f4898a.I() : j16;
        long jQ = (i5 & 4096) != 0 ? u.a.f4898a.q() : j17;
        long jA = (i5 & 8192) != 0 ? u.a.f4898a.a() : j18;
        long jG = (i5 & 16384) != 0 ? u.a.f4898a.g() : j19;
        long jY = (i5 & 32768) != 0 ? u.a.f4898a.y() : j20;
        long jN = (i5 & 65536) != 0 ? u.a.f4898a.n() : j21;
        long jG2 = (i5 & 131072) != 0 ? u.a.f4898a.G() : j22;
        long jO = (i5 & 262144) != 0 ? u.a.f4898a.o() : j23;
        long j43 = (i5 & 524288) != 0 ? j42 : j24;
        long jF = (i5 & 1048576) != 0 ? u.a.f4898a.f() : j25;
        long jD = (i5 & 2097152) != 0 ? u.a.f4898a.d() : j26;
        long jB = (i5 & 4194304) != 0 ? u.a.f4898a.b() : j27;
        long jH2 = (i5 & 8388608) != 0 ? u.a.f4898a.h() : j28;
        long jC = (i5 & 16777216) != 0 ? u.a.f4898a.c() : j29;
        long jI2 = (i5 & 33554432) != 0 ? u.a.f4898a.i() : j30;
        long jR = (i5 & 67108864) != 0 ? u.a.f4898a.r() : j31;
        long jS = (i5 & 134217728) != 0 ? u.a.f4898a.s() : j32;
        long jV = (i5 & 268435456) != 0 ? u.a.f4898a.v() : j33;
        long jZ = (i5 & 536870912) != 0 ? u.a.f4898a.z() : j34;
        long jA2 = (i5 & 1073741824) != 0 ? u.a.f4898a.A() : j35;
        long jB2 = (i5 & Integer.MIN_VALUE) != 0 ? u.a.f4898a.B() : j36;
        long jC2 = (i6 & 1) != 0 ? u.a.f4898a.C() : j37;
        long jD2 = (i6 & 2) != 0 ? u.a.f4898a.D() : j38;
        long jE2 = (i6 & 4) != 0 ? u.a.f4898a.E() : j39;
        if ((i6 & 8) != 0) {
            j40 = u.a.f4898a.F();
        }
        return d(j42, j41, jU, jK, jE, jW, jL, jX, jM, jH, jP, jI, jQ, jA, jG, jY, jN, jG2, jO, j43, jF, jD, jB, jH2, jC, jI2, jR, jS, jV, jZ, jA2, jB2, jC2, jD2, jE2, j40);
    }

    public static final s2 f() {
        return f4520a;
    }

    public static final s.b g(long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40) {
        return new s.b(j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j40, j35, j36, j37, j38, j39, null);
    }

    public static /* synthetic */ s.b h(long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, int i5, int i6, Object obj) {
        long jT = (i5 & 1) != 0 ? u.b.f4924a.t() : j5;
        long j41 = (i5 & 2) != 0 ? u.b.f4924a.j() : j6;
        long jU = (i5 & 4) != 0 ? u.b.f4924a.u() : j7;
        long jK = (i5 & 8) != 0 ? u.b.f4924a.k() : j8;
        long jE = (i5 & 16) != 0 ? u.b.f4924a.e() : j9;
        long jW = (i5 & 32) != 0 ? u.b.f4924a.w() : j10;
        long jL = (i5 & 64) != 0 ? u.b.f4924a.l() : j11;
        long jX = (i5 & 128) != 0 ? u.b.f4924a.x() : j12;
        long j42 = jT;
        long jM = (i5 & 256) != 0 ? u.b.f4924a.m() : j13;
        long jH = (i5 & 512) != 0 ? u.b.f4924a.H() : j14;
        long jP = (i5 & 1024) != 0 ? u.b.f4924a.p() : j15;
        long jI = (i5 & 2048) != 0 ? u.b.f4924a.I() : j16;
        long jQ = (i5 & 4096) != 0 ? u.b.f4924a.q() : j17;
        long jA = (i5 & 8192) != 0 ? u.b.f4924a.a() : j18;
        long jG = (i5 & 16384) != 0 ? u.b.f4924a.g() : j19;
        long jY = (i5 & 32768) != 0 ? u.b.f4924a.y() : j20;
        long jN = (i5 & 65536) != 0 ? u.b.f4924a.n() : j21;
        long jG2 = (i5 & 131072) != 0 ? u.b.f4924a.G() : j22;
        long jO = (i5 & 262144) != 0 ? u.b.f4924a.o() : j23;
        long j43 = (i5 & 524288) != 0 ? j42 : j24;
        long jF = (i5 & 1048576) != 0 ? u.b.f4924a.f() : j25;
        long jD = (i5 & 2097152) != 0 ? u.b.f4924a.d() : j26;
        long jB = (i5 & 4194304) != 0 ? u.b.f4924a.b() : j27;
        long jH2 = (i5 & 8388608) != 0 ? u.b.f4924a.h() : j28;
        long jC = (i5 & 16777216) != 0 ? u.b.f4924a.c() : j29;
        long jI2 = (i5 & 33554432) != 0 ? u.b.f4924a.i() : j30;
        long jR = (i5 & 67108864) != 0 ? u.b.f4924a.r() : j31;
        long jS = (i5 & 134217728) != 0 ? u.b.f4924a.s() : j32;
        long jV = (i5 & 268435456) != 0 ? u.b.f4924a.v() : j33;
        long jZ = (i5 & 536870912) != 0 ? u.b.f4924a.z() : j34;
        long jA2 = (i5 & 1073741824) != 0 ? u.b.f4924a.A() : j35;
        long jB2 = (i5 & Integer.MIN_VALUE) != 0 ? u.b.f4924a.B() : j36;
        long jC2 = (i6 & 1) != 0 ? u.b.f4924a.C() : j37;
        long jD2 = (i6 & 2) != 0 ? u.b.f4924a.D() : j38;
        long jE2 = (i6 & 4) != 0 ? u.b.f4924a.E() : j39;
        if ((i6 & 8) != 0) {
            j40 = u.b.f4924a.F();
        }
        return g(j42, j41, jU, jK, jE, jW, jL, jX, jM, jH, jP, jI, jQ, jA, jG, jY, jN, jG2, jO, j43, jF, jD, jB, jH2, jC, jI2, jR, jS, jV, jZ, jA2, jB2, jC2, jD2, jE2, j40);
    }

    public static final long i(s.b bVar, float f5) {
        if (y1.h.g(f5, y1.h.e(0))) {
            return bVar.u();
        }
        return z0.h(x0.j(bVar.B(), ((((float) Math.log(f5 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), bVar.u());
    }
}
