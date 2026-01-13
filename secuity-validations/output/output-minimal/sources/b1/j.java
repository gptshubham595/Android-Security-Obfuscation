package b1;

import d1.a1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j {
    public static final o0.g a(i iVar) {
        o0.g gVarC0;
        i iVarL = iVar.L();
        return (iVarL == null || (gVarC0 = i.c0(iVarL, iVar, false, 2, null)) == null) ? new o0.g(0.0f, 0.0f, (int) (iVar.d0() >> 32), (int) (iVar.d0() & 4294967295L)) : gVarC0;
    }

    public static final o0.g b(i iVar) {
        return i.c0(d(iVar), iVar, false, 2, null);
    }

    public static final o0.g c(i iVar) {
        i iVarD = d(iVar);
        float fD0 = (int) (iVarD.d0() >> 32);
        float fD02 = (int) (iVarD.d0() & 4294967295L);
        o0.g gVarC0 = i.c0(iVarD, iVar, false, 2, null);
        float fE = gVarC0.e();
        if (fE < 0.0f) {
            fE = 0.0f;
        }
        if (fE > fD0) {
            fE = fD0;
        }
        float fH = gVarC0.h();
        if (fH < 0.0f) {
            fH = 0.0f;
        }
        if (fH > fD02) {
            fH = fD02;
        }
        float f5 = gVarC0.f();
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 <= fD0) {
            fD0 = f5;
        }
        float fC = gVarC0.c();
        float f6 = fC >= 0.0f ? fC : 0.0f;
        if (f6 <= fD02) {
            fD02 = f6;
        }
        if (fE == fD0 || fH == fD02) {
            return o0.g.f3821e.a();
        }
        long jI = iVarD.I(o0.f.e((Float.floatToRawIntBits(fE) << 32) | (Float.floatToRawIntBits(fH) & 4294967295L)));
        long jI2 = iVarD.I(o0.f.e((Float.floatToRawIntBits(fH) & 4294967295L) | (Float.floatToRawIntBits(fD0) << 32)));
        long jI3 = iVarD.I(o0.f.e((Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD02) & 4294967295L)));
        long jI4 = iVarD.I(o0.f.e((Float.floatToRawIntBits(fD02) & 4294967295L) | (Float.floatToRawIntBits(fE) << 32)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jI4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jI3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jI & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jI2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jI4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jI3 & 4294967295L));
        return new o0.g(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final i d(i iVar) {
        i iVar2;
        i iVarL = iVar.L();
        while (true) {
            i iVar3 = iVarL;
            iVar2 = iVar;
            iVar = iVar3;
            if (iVar == null) {
                break;
            }
            iVarL = iVar.L();
        }
        a1 a1Var = iVar2 instanceof a1 ? (a1) iVar2 : null;
        if (a1Var == null) {
            return iVar2;
        }
        a1 a1VarI2 = a1Var.i2();
        while (true) {
            a1 a1Var2 = a1VarI2;
            a1 a1Var3 = a1Var;
            a1Var = a1Var2;
            if (a1Var == null) {
                return a1Var3;
            }
            a1VarI2 = a1Var.i2();
        }
    }

    public static final long e(i iVar) {
        return iVar.h0(o0.f.f3816b.c());
    }

    public static final long f(i iVar) {
        return iVar.d(o0.f.f3816b.c());
    }
}
