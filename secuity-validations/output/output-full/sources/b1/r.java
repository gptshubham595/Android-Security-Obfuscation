package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r extends s0 {
    @Override // b1.r0
    public final int S(z0.h hVar) {
        w0 w0Var = this.f507q.f428q.G.f470q;
        p3.g.b(w0Var);
        l0 l0Var = w0Var.f554t;
        n0 n0Var = w0Var.f543i;
        if (n0Var.f457d == e0.f343e) {
            l0Var.f443d = true;
            if (l0Var.f441b) {
                n0Var.f459f = true;
                n0Var.f460g = true;
            }
        } else {
            l0Var.f444e = true;
        }
        r rVar = w0Var.E().Q;
        if (rVar != null) {
            rVar.f503m = true;
        }
        w0Var.h();
        r rVar2 = w0Var.E().Q;
        if (rVar2 != null) {
            rVar2.f503m = false;
        }
        Integer num = (Integer) l0Var.f446g.get(hVar);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f512v.h(iIntValue, hVar);
        return iIntValue;
    }

    @Override // z0.y
    public final z0.d0 c(long j4) {
        Q(j4);
        k1 k1Var = this.f507q;
        x.e eVarV = k1Var.f428q.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            w0 w0Var = ((k0) objArr[i5]).G.f470q;
            p3.g.b(w0Var);
            w0Var.f547m = g0.f374f;
        }
        k0 k0Var = k1Var.f428q;
        s0.h0(this, k0Var.f425x.a(this, k0Var.k(), j4));
        return this;
    }

    @Override // b1.s0
    public final void i0() {
        w0 w0Var = this.f507q.f428q.G.f470q;
        p3.g.b(w0Var);
        w0Var.U();
    }
}
