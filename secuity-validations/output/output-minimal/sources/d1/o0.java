package d1;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o0 extends a {
    public o0(b bVar) {
        super(bVar, null);
    }

    @Override // d1.a
    protected long d(a1 a1Var, long j5) {
        q0 q0VarB2 = a1Var.b2();
        v3.n.b(q0VarB2);
        long jI1 = q0VarB2.i1();
        float fG = y1.m.g(jI1);
        float fH = y1.m.h(jI1);
        return o0.f.m(o0.f.e((Float.floatToRawIntBits(fG) << 32) | (Float.floatToRawIntBits(fH) & 4294967295L)), j5);
    }

    @Override // d1.a
    protected Map e(a1 a1Var) {
        q0 q0VarB2 = a1Var.b2();
        v3.n.b(q0VarB2);
        return q0VarB2.f1().z();
    }

    @Override // d1.a
    protected int i(a1 a1Var, b1.a aVar) {
        q0 q0VarB2 = a1Var.b2();
        v3.n.b(q0VarB2);
        return q0VarB2.b1(aVar);
    }
}
