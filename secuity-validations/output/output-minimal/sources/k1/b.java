package k1;

import d1.u1;
import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b extends k.c implements u1 {
    private boolean A;
    private boolean B;
    private u3.l C;

    public b(boolean z4, boolean z5, u3.l lVar) {
        this.A = z4;
        this.B = z5;
        this.C = lVar;
    }

    @Override // d1.u1
    public boolean C0() {
        return this.B;
    }

    @Override // d1.u1
    public boolean E0() {
        return this.A;
    }

    @Override // d1.u1
    public void q0(b0 b0Var) {
        this.C.i(b0Var);
    }

    public final void w1(boolean z4) {
        this.A = z4;
    }

    public final void x1(u3.l lVar) {
        this.C = lVar;
    }
}
