package s0;

import p0.i1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e {
    public static final void a(r0.f fVar, c cVar) {
        cVar.h(fVar.a0().n(), fVar.a0().r());
    }

    public static final void b(c cVar, i1 i1Var) {
        if (i1Var instanceof i1.b) {
            i1.b bVar = (i1.b) i1Var;
            float fE = bVar.b().e();
            float fH = bVar.b().h();
            long jE = o0.f.e((Float.floatToRawIntBits(fE) << 32) | (Float.floatToRawIntBits(fH) & 4294967295L));
            o0.g gVarB = bVar.b();
            float f5 = gVarB.f() - gVarB.e();
            o0.g gVarB2 = bVar.b();
            float fC = gVarB2.c() - gVarB2.h();
            cVar.T(jE, o0.k.d((Float.floatToRawIntBits(fC) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32)));
            return;
        }
        if (i1Var instanceof i1.a) {
            cVar.Q(((i1.a) i1Var).b());
            return;
        }
        if (!(i1Var instanceof i1.c)) {
            throw new i3.l();
        }
        i1.c cVar2 = (i1.c) i1Var;
        if (cVar2.c() != null) {
            cVar.Q(cVar2.c());
            return;
        }
        o0.i iVarB = cVar2.b();
        float fE2 = iVarB.e();
        float fG = iVarB.g();
        long jE2 = o0.f.e((Float.floatToRawIntBits(fE2) << 32) | (Float.floatToRawIntBits(fG) & 4294967295L));
        float fJ = iVarB.j();
        float fD = iVarB.d();
        cVar.Y(jE2, o0.k.d((Float.floatToRawIntBits(fD) & 4294967295L) | (Float.floatToRawIntBits(fJ) << 32)), Float.intBitsToFloat((int) (iVarB.b() >> 32)));
    }
}
