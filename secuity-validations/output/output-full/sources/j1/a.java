package j1;

import android.os.Handler;
import b1.g1;
import b1.i0;
import b1.k0;
import b1.k1;
import b1.q1;
import c1.v;
import c1.w1;
import f0.a0;
import i.b0;
import o.d;
import x.e;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f1793a;

    /* renamed from: b, reason: collision with root package name */
    public final b f1794b;

    /* renamed from: c, reason: collision with root package name */
    public final b0 f1795c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1796d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1797e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1798f;

    /* renamed from: g, reason: collision with root package name */
    public v f1799g;

    /* renamed from: h, reason: collision with root package name */
    public long f1800h;

    /* renamed from: i, reason: collision with root package name */
    public final i0 f1801i;

    /* renamed from: j, reason: collision with root package name */
    public final m0.a f1802j;

    public a() {
        a0 a0Var = new a0();
        a0Var.f1141b = new long[192];
        a0Var.f1142c = new long[192];
        this.f1793a = a0Var;
        this.f1794b = new b();
        this.f1795c = new b0();
        this.f1800h = -1L;
        this.f1801i = new i0(3, this);
        this.f1802j = new m0.a();
    }

    public static long a(k1 k1Var, long j4) {
        float[] fArrB;
        int iD;
        q1 q1Var = k1Var.K;
        if (q1Var == null || (iD = r3.a.d((fArrB = ((w1) q1Var).b()))) == 3) {
            return j4;
        }
        if ((iD & 2) == 0) {
            return 9223372034707292159L;
        }
        return d.x(n0.v.i(fArrB, (Float.floatToRawIntBits((int) (j4 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j4 >> 32)) << 32)));
    }

    public static long h(k0 k0Var) {
        g1 g1Var = k0Var.F;
        k1 k1Var = g1Var.f379d;
        long jQ = 0;
        for (k1 k1Var2 = g1Var.f378c; k1Var2 != null && k1Var2 != k1Var; k1Var2 = k1Var2.f430s) {
            long jA = a(k1Var2, jQ);
            if (o1.b.j(jA, 9223372034707292159L)) {
                return 9223372034707292159L;
            }
            jQ = o1.b.q(jA, k1Var2.B);
        }
        return jQ;
    }

    public static void i(k0 k0Var) {
        long jH;
        k1 k1Var = k0Var.F.f379d;
        long jA = a(k1Var, 0L);
        long jQ = 9223372034707292159L;
        if (!r3.a.e(jA)) {
            k0Var.f407f = 9223372034707292159L;
            return;
        }
        long jQ2 = o1.b.q(jA, k1Var.B);
        k0 k0VarR = k0Var.r();
        if (k0VarR != null) {
            if (!r3.a.e(k0VarR.f407f)) {
                i(k0VarR);
            }
            long j4 = k0VarR.f407f;
            if (r3.a.e(j4)) {
                if (k0VarR.f410i) {
                    jH = h(k0VarR);
                    k0VarR.f409h = jH;
                    k0VarR.f410i = false;
                } else {
                    jH = k0VarR.f409h;
                }
                if (r3.a.e(jH)) {
                    jQ = o1.b.q(o1.b.q(j4, jH), jQ2);
                }
            }
        } else {
            jQ = jQ2;
        }
        k0Var.f407f = jQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.a.b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(b1.k0 r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.a.c(b1.k0, boolean):void");
    }

    public final void d(k0 k0Var) {
        e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            c(k0Var2, false);
            d(k0Var2);
        }
    }

    public final void e(k0 k0Var) {
        this.f1796d = true;
        int i4 = k0Var.f406e & 67108863;
        a0 a0Var = this.f1793a;
        long[] jArr = (long[]) a0Var.f1141b;
        int i5 = a0Var.f1140a;
        int i6 = 0;
        while (true) {
            if (i6 >= jArr.length - 2 || i6 >= i5) {
                break;
            }
            int i7 = i6 + 2;
            long j4 = jArr[i7];
            if ((((int) j4) & 67108863) == i4) {
                jArr[i7] = 2305843009213693952L | j4;
                break;
            }
            i6 += 3;
        }
        v vVar = this.f1799g;
        boolean z4 = vVar != null;
        long j5 = this.f1794b.f1804b;
        if (j5 >= 0 || !z4) {
            if (this.f1800h == j5 && z4) {
                return;
            }
            if (vVar != null) {
                Handler handler = h0.a.f1333a;
                h0.a.f1333a.removeCallbacks(vVar);
            }
            Handler handler2 = h0.a.f1333a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j5, 16 + jCurrentTimeMillis);
            this.f1800h = jMax;
            v vVar2 = new v(this.f1801i, 1);
            h0.a.f1333a.postDelayed(vVar2, jMax - jCurrentTimeMillis);
            this.f1799g = vVar2;
        }
    }

    public final void f(k0 k0Var) {
        long jH = h(k0Var);
        if (!r3.a.e(jH)) {
            d(k0Var);
            return;
        }
        k0Var.f409h = jH;
        k0Var.f410i = false;
        e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            g((k0) objArr[i5], false);
        }
        e(k0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(b1.k0 r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.a.g(b1.k0, boolean):void");
    }

    public final void j(k0 k0Var) {
        int i4 = k0Var.f406e & 67108863;
        a0 a0Var = this.f1793a;
        long[] jArr = (long[]) a0Var.f1141b;
        int i5 = a0Var.f1140a;
        int i6 = 0;
        while (true) {
            if (i6 >= jArr.length - 2 || i6 >= i5) {
                break;
            }
            int i7 = i6 + 2;
            if ((((int) jArr[i7]) & 67108863) == i4) {
                jArr[i6] = -1;
                jArr[i6 + 1] = -1;
                jArr[i7] = 2305843009213693951L;
                break;
            }
            i6 += 3;
        }
        this.f1796d = true;
        this.f1798f = true;
    }
}
