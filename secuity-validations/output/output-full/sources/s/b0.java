package s;

import l1.g0;
import v.i0;
import v.o1;
import v.r1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f2696a = new i0(c.f2705n);

    public static final void a(g0 g0Var, v.q qVar, int i4) {
        d0.f fVar = b3.c.f585b;
        qVar.U(-460300127);
        int i5 = (qVar.d(g0Var) ? 4 : 2) | i4 | (qVar.f(fVar) ? 32 : 16);
        if ((i5 & 19) == 18 && qVar.y()) {
            qVar.P();
        } else {
            o1 o1Var = f2696a;
            g0 g0Var2 = (g0) qVar.h(o1Var);
            g0Var2.getClass();
            if (g0Var != null && !g0Var.equals(g0.f1976d)) {
                g0Var2 = new g0(g0Var2.f1977a.c(g0Var.f1977a), g0Var2.f1978b.a(g0Var.f1978b));
            }
            v.y.a(o1Var.a(g0Var2), fVar, qVar, (i5 & 112) | 8);
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new c1.a(g0Var, i4);
        }
    }

    public static final void b(String str, h0.m mVar, long j4, long j5, long j6, long j7, int i4, boolean z4, int i5, int i6, g0 g0Var, v.q qVar, int i7) {
        int i8;
        long j8;
        long j9;
        int i9;
        g0 g0Var2;
        boolean z5;
        int i10;
        long j10;
        int i11;
        long j11;
        long jB;
        int i12;
        boolean z6;
        boolean z7;
        int i13;
        long j12;
        long j13;
        long j14;
        long j15;
        boolean z8;
        int i14;
        g0 g0Var3;
        int i15;
        qVar.U(-2055108902);
        if ((i7 & 6) == 0) {
            i8 = i7 | (qVar.d(str) ? 4 : 2);
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= qVar.d(mVar) ? 32 : 16;
        }
        int i16 = i8 | 920350080;
        if ((306783379 & i16) == 306783378 && qVar.y()) {
            qVar.P();
            j12 = j4;
            j13 = j5;
            j14 = j6;
            j15 = j7;
            i13 = i4;
            z8 = z4;
            i14 = i5;
            i15 = i6;
            g0Var3 = g0Var;
        } else {
            qVar.Q(-127, null, 0, null);
            if ((i7 & 1) == 0 || qVar.w()) {
                j8 = n0.l.f2270f;
                j9 = w1.k.f3644c;
                i9 = 1;
                g0Var2 = (g0) qVar.h(f2696a);
                z5 = true;
                i10 = 1;
                j10 = j9;
                i11 = Integer.MAX_VALUE;
                j11 = j10;
            } else {
                qVar.P();
                j8 = j4;
                j9 = j5;
                j11 = j6;
                j10 = j7;
                i9 = i4;
                z5 = z4;
                i11 = i5;
                i10 = i6;
                g0Var2 = g0Var;
            }
            qVar.o();
            qVar.T(-1827892941);
            if (j8 != 16) {
                i12 = i16;
                z6 = z5;
                jB = j8;
                z7 = false;
            } else {
                qVar.T(-1827892168);
                jB = g0Var2.b();
                if (jB != 16) {
                    i12 = i16;
                    z6 = z5;
                } else {
                    i12 = i16;
                    z6 = z5;
                    jB = ((n0.l) qVar.h(h.f2762a)).f2272a;
                }
                z7 = false;
                qVar.n(false);
            }
            qVar.n(z7);
            g0 g0Var4 = g0Var2;
            boolean z9 = z6;
            int i17 = i11;
            int i18 = i10;
            r3.a.a(str, mVar, g0.c(g0Var4, jB, j9, j11, Integer.MIN_VALUE, j10, 16609104), i9, z9, i17, i18, qVar, (i12 & 126) | 14380032);
            long j16 = j10;
            i13 = i9;
            j12 = j8;
            j13 = j9;
            j14 = j11;
            j15 = j16;
            z8 = z9;
            i14 = i17;
            g0Var3 = g0Var4;
            i15 = i18;
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new a0(str, mVar, j12, j13, j14, j15, i13, z8, i14, i15, g0Var3, i7);
        }
    }
}
