package z0;

import b1.y1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w extends c0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3964d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f3965e;

    public /* synthetic */ w(int i4, Object obj) {
        this.f3964d = i4;
        this.f3965e = obj;
    }

    @Override // z0.c0
    public float b(j jVar) {
        float fIntBitsToFloat;
        int iW;
        switch (this.f3964d) {
            case 0:
                o3.e eVar = jVar.f3873a;
                if (eVar != null) {
                    return ((Number) eVar.g(this, Float.valueOf(Float.NaN))).floatValue();
                }
                b1.r0 r0Var = (b1.r0) this.f3965e;
                if (r0Var.f503m) {
                    return Float.NaN;
                }
                b1.r0 r0Var2 = r0Var;
                while (true) {
                    y1 y1Var = r0Var2.f505o;
                    if (!Float.isNaN((y1Var == null || (iW = e3.l.W(y1Var.f573b, jVar)) < 0) ? Float.NaN : y1Var.f574c[iW])) {
                        r0Var2.R(r0Var.Z(), jVar);
                        m mVarX = r0Var2.X();
                        m mVarX2 = r0Var.X();
                        switch (jVar.f3874b) {
                            case 0:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (mVarX2.z(mVarX, (Float.floatToRawIntBits(r3) & 4294967295L) | (Float.floatToRawIntBits(((int) (mVarX.x() >> 32)) / 2.0f) << 32)) & 4294967295L));
                                break;
                            default:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (mVarX2.z(mVarX, (Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(((int) (mVarX.x() & 4294967295L)) / 2.0f) & 4294967295L)) >> 32));
                                break;
                        }
                        return fIntBitsToFloat;
                    }
                    b1.r0 r0VarB0 = r0Var2.b0();
                    if (r0VarB0 == null) {
                        r0Var2.R(r0Var.Z(), jVar);
                        return Float.NaN;
                    }
                    r0Var2 = r0VarB0;
                }
                break;
            default:
                return super.b(jVar);
        }
    }

    @Override // z0.c0
    public final w1.i c() {
        switch (this.f3964d) {
            case 0:
                return ((b1.r0) this.f3965e).getLayoutDirection();
            default:
                return ((c1.w) this.f3965e).getLayoutDirection();
        }
    }

    @Override // z0.c0
    public final int e() {
        switch (this.f3964d) {
            case 0:
                return ((b1.r0) this.f3965e).L();
            default:
                return ((c1.w) this.f3965e).getRoot().G.f469p.f3853d;
        }
    }

    @Override // w1.c
    public final float i() {
        switch (this.f3964d) {
            case 0:
                return ((b1.r0) this.f3965e).i();
            default:
                return ((c1.w) this.f3965e).getDensity().i();
        }
    }

    @Override // w1.c
    public final float l() {
        switch (this.f3964d) {
            case 0:
                return ((b1.r0) this.f3965e).l();
            default:
                return ((c1.w) this.f3965e).getDensity().l();
        }
    }
}
