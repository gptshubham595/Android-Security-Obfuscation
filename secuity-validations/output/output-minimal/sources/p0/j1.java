package p0;

import p0.i1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j1 {
    public static final void a(r0.f fVar, i1 i1Var, o0 o0Var, float f5, r0.g gVar, y0 y0Var, int i5) {
        if (i1Var instanceof i1.b) {
            o0.g gVarB = ((i1.b) i1Var).b();
            fVar.e0(o0Var, g(gVarB), e(gVarB), f5, gVar, y0Var, i5);
            return;
        }
        if (!(i1Var instanceof i1.c)) {
            if (!(i1Var instanceof i1.a)) {
                throw new i3.l();
            }
            fVar.H(((i1.a) i1Var).b(), o0Var, f5, gVar, y0Var, i5);
            return;
        }
        i1.c cVar = (i1.c) i1Var;
        m1 m1VarC = cVar.c();
        if (m1VarC != null) {
            fVar.H(m1VarC, o0Var, f5, gVar, y0Var, i5);
            return;
        }
        o0.i iVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iVarB.b() >> 32));
        fVar.H0(o0Var, h(iVarB), f(iVarB), o0.a.b((Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), f5, gVar, y0Var, i5);
    }

    public static /* synthetic */ void b(r0.f fVar, i1 i1Var, o0 o0Var, float f5, r0.g gVar, y0 y0Var, int i5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            f5 = 1.0f;
        }
        float f6 = f5;
        if ((i6 & 8) != 0) {
            gVar = r0.j.f4378a;
        }
        r0.g gVar2 = gVar;
        if ((i6 & 16) != 0) {
            y0Var = null;
        }
        y0 y0Var2 = y0Var;
        if ((i6 & 32) != 0) {
            i5 = r0.f.f4373j.a();
        }
        a(fVar, i1Var, o0Var, f6, gVar2, y0Var2, i5);
    }

    public static final void c(r0.f fVar, i1 i1Var, long j5, float f5, r0.g gVar, y0 y0Var, int i5) {
        if (i1Var instanceof i1.b) {
            o0.g gVarB = ((i1.b) i1Var).b();
            fVar.E(j5, g(gVarB), e(gVarB), f5, gVar, y0Var, i5);
            return;
        }
        if (!(i1Var instanceof i1.c)) {
            if (!(i1Var instanceof i1.a)) {
                throw new i3.l();
            }
            fVar.R0(((i1.a) i1Var).b(), j5, f5, gVar, y0Var, i5);
            return;
        }
        i1.c cVar = (i1.c) i1Var;
        m1 m1VarC = cVar.c();
        if (m1VarC != null) {
            fVar.R0(m1VarC, j5, f5, gVar, y0Var, i5);
            return;
        }
        o0.i iVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iVarB.b() >> 32));
        fVar.D0(j5, h(iVarB), f(iVarB), o0.a.b((Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), gVar, f5, y0Var, i5);
    }

    public static /* synthetic */ void d(r0.f fVar, i1 i1Var, long j5, float f5, r0.g gVar, y0 y0Var, int i5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            f5 = 1.0f;
        }
        float f6 = f5;
        if ((i6 & 8) != 0) {
            gVar = r0.j.f4378a;
        }
        r0.g gVar2 = gVar;
        if ((i6 & 16) != 0) {
            y0Var = null;
        }
        c(fVar, i1Var, j5, f6, gVar2, y0Var, (i6 & 32) != 0 ? r0.f.f4373j.a() : i5);
    }

    private static final long e(o0.g gVar) {
        float f5 = gVar.f() - gVar.e();
        float fC = gVar.c() - gVar.h();
        return o0.k.d((Float.floatToRawIntBits(fC) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
    }

    private static final long f(o0.i iVar) {
        float fJ = iVar.j();
        float fD = iVar.d();
        return o0.k.d((Float.floatToRawIntBits(fJ) << 32) | (Float.floatToRawIntBits(fD) & 4294967295L));
    }

    private static final long g(o0.g gVar) {
        float fE = gVar.e();
        float fH = gVar.h();
        return o0.f.e((Float.floatToRawIntBits(fE) << 32) | (Float.floatToRawIntBits(fH) & 4294967295L));
    }

    private static final long h(o0.i iVar) {
        float fE = iVar.e();
        float fG = iVar.g();
        return o0.f.e((Float.floatToRawIntBits(fE) << 32) | (Float.floatToRawIntBits(fG) & 4294967295L));
    }
}
