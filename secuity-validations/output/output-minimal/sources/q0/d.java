package q0;

import q0.b;
import q0.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final double a(double d5, double d6, double d7, double d8, double d9, double d10) {
        return Math.copySign(o(d5 < 0.0d ? -d5 : d5, d6, d7, d8, d9, d10), d5);
    }

    public static final double b(double d5, double d6, double d7, double d8, double d9, double d10) {
        return Math.copySign(q(d5 < 0.0d ? -d5 : d5, d6, d7, d8, d9, d10), d5);
    }

    public static final c c(c cVar, i0 i0Var, a aVar) {
        if (b.e(cVar.e(), b.f4155a.b())) {
            v3.n.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            f0 f0Var = (f0) cVar;
            if (!f(f0Var.B(), i0Var)) {
                return new f0(f0Var, l(e(aVar.b(), f0Var.B().c(), i0Var.c()), f0Var.A()), i0Var);
            }
        }
        return cVar;
    }

    public static /* synthetic */ c d(c cVar, i0 i0Var, a aVar, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            aVar = a.f4149b.a();
        }
        return c(cVar, i0Var, aVar);
    }

    public static final float[] e(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArrN = n(fArr, fArr2);
        float[] fArrN2 = n(fArr, fArr3);
        return l(k(fArr), m(new float[]{fArrN2[0] / fArrN[0], fArrN2[1] / fArrN[1], fArrN2[2] / fArrN[2]}, fArr));
    }

    public static final boolean f(i0 i0Var, i0 i0Var2) {
        if (i0Var == i0Var2) {
            return true;
        }
        return Math.abs(i0Var.a() - i0Var2.a()) < 0.001f && Math.abs(i0Var.b() - i0Var2.b()) < 0.001f;
    }

    public static final boolean g(float[] fArr, float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (Float.compare(fArr[i5], fArr2[i5]) != 0 && Math.abs(fArr[i5] - fArr2[i5]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    public static final l h(c cVar, c cVar2, int i5) {
        int iB = cVar.b();
        int iB2 = cVar2.b();
        if ((iB | iB2) < 0) {
            return j(cVar, cVar2, i5);
        }
        i.d0 d0VarA = m.a();
        int i6 = iB | (iB2 << 6) | (i5 << 12);
        Object objB = d0VarA.b(i6);
        if (objB == null) {
            objB = j(cVar, cVar2, i5);
            d0VarA.q(i6, objB);
        }
        return (l) objB;
    }

    public static /* synthetic */ l i(c cVar, c cVar2, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            cVar2 = k.f4196a.q();
        }
        if ((i6 & 2) != 0) {
            i5 = r.f4250a.b();
        }
        return h(cVar, cVar2, i5);
    }

    private static final l j(c cVar, c cVar2, int i5) {
        if (cVar == cVar2) {
            return l.f4222g.c(cVar);
        }
        long jE = cVar.e();
        b.a aVar = b.f4155a;
        v3.h hVar = null;
        if (!b.e(jE, aVar.b()) || !b.e(cVar2.e(), aVar.b())) {
            return new l(cVar, cVar2, i5, hVar);
        }
        v3.n.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        v3.n.c(cVar2, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        return new l.b((f0) cVar, (f0) cVar2, i5, hVar);
    }

    public static final float[] k(float[] fArr) {
        float f5 = fArr[0];
        float f6 = fArr[3];
        float f7 = fArr[6];
        float f8 = fArr[1];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = fArr[2];
        float f12 = fArr[5];
        float f13 = fArr[8];
        float f14 = (f9 * f13) - (f10 * f12);
        float f15 = (f10 * f11) - (f8 * f13);
        float f16 = (f8 * f12) - (f9 * f11);
        float f17 = (f5 * f14) + (f6 * f15) + (f7 * f16);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f14 / f17;
        fArr2[1] = f15 / f17;
        fArr2[2] = f16 / f17;
        fArr2[3] = ((f7 * f12) - (f6 * f13)) / f17;
        fArr2[4] = ((f13 * f5) - (f7 * f11)) / f17;
        fArr2[5] = ((f11 * f6) - (f12 * f5)) / f17;
        fArr2[6] = ((f6 * f10) - (f7 * f9)) / f17;
        fArr2[7] = ((f7 * f8) - (f10 * f5)) / f17;
        fArr2[8] = ((f5 * f9) - (f6 * f8)) / f17;
        return fArr2;
    }

    public static final float[] l(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f5 = fArr[0] * fArr2[0];
        float f6 = fArr[3];
        float f7 = fArr2[1];
        float f8 = fArr[6];
        float f9 = fArr2[2];
        fArr3[0] = f5 + (f6 * f7) + (f8 * f9);
        float f10 = fArr[1];
        float f11 = fArr2[0];
        float f12 = fArr[4];
        float f13 = fArr[7];
        fArr3[1] = (f10 * f11) + (f7 * f12) + (f13 * f9);
        float f14 = fArr[2] * f11;
        float f15 = fArr[5];
        float f16 = f14 + (fArr2[1] * f15);
        float f17 = fArr[8];
        fArr3[2] = f16 + (f9 * f17);
        float f18 = fArr[0];
        float f19 = fArr2[3] * f18;
        float f20 = fArr2[4];
        float f21 = f19 + (f6 * f20);
        float f22 = fArr2[5];
        fArr3[3] = f21 + (f8 * f22);
        float f23 = fArr[1];
        float f24 = fArr2[3];
        fArr3[4] = (f23 * f24) + (f12 * f20) + (f13 * f22);
        float f25 = fArr[2];
        fArr3[5] = (f24 * f25) + (f15 * fArr2[4]) + (f22 * f17);
        float f26 = f18 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = f26 + (f27 * f28);
        float f30 = fArr2[8];
        fArr3[6] = f29 + (f8 * f30);
        float f31 = fArr2[6];
        fArr3[7] = (f23 * f31) + (fArr[4] * f28) + (f13 * f30);
        fArr3[8] = (f25 * f31) + (fArr[5] * fArr2[7]) + (f17 * f30);
        return fArr3;
    }

    public static final float[] m(float[] fArr, float[] fArr2) {
        float f5 = fArr[0];
        float f6 = fArr2[0] * f5;
        float f7 = fArr[1];
        float f8 = fArr2[1] * f7;
        float f9 = fArr[2];
        return new float[]{f6, f8, fArr2[2] * f9, fArr2[3] * f5, fArr2[4] * f7, fArr2[5] * f9, f5 * fArr2[6], f7 * fArr2[7], f9 * fArr2[8]};
    }

    public static final float[] n(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f5 = fArr2[0];
        float f6 = fArr2[1];
        float f7 = fArr2[2];
        fArr2[0] = (fArr[0] * f5) + (fArr[3] * f6) + (fArr[6] * f7);
        fArr2[1] = (fArr[1] * f5) + (fArr[4] * f6) + (fArr[7] * f7);
        fArr2[2] = (fArr[2] * f5) + (fArr[5] * f6) + (fArr[8] * f7);
        return fArr2;
    }

    public static final double o(double d5, double d6, double d7, double d8, double d9, double d10) {
        return d5 >= d9 * d8 ? (Math.pow(d5, 1.0d / d10) - d7) / d6 : d5 / d8;
    }

    public static final double p(double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12) {
        return d5 >= d9 * d8 ? (Math.pow(d5 - d10, 1.0d / d12) - d7) / d6 : (d5 - d11) / d8;
    }

    public static final double q(double d5, double d6, double d7, double d8, double d9, double d10) {
        return d5 >= d9 ? Math.pow((d6 * d5) + d7, d10) : d8 * d5;
    }

    public static final double r(double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12) {
        return d5 >= d9 ? Math.pow((d6 * d5) + d7, d12) + d10 : (d8 * d5) + d11;
    }
}
