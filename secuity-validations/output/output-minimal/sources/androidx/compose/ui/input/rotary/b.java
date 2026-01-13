package androidx.compose.ui.input.rotary;

import i0.k;
import u3.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b extends k.c implements z0.a {
    private l A;
    private l B;

    public b(l lVar, l lVar2) {
        this.A = lVar;
        this.B = lVar2;
    }

    @Override // z0.a
    public boolean U(z0.b bVar) {
        l lVar = this.A;
        if (lVar != null) {
            return ((Boolean) lVar.i(bVar)).booleanValue();
        }
        return false;
    }

    @Override // z0.a
    public boolean m0(z0.b bVar) {
        l lVar = this.B;
        if (lVar != null) {
            return ((Boolean) lVar.i(bVar)).booleanValue();
        }
        return false;
    }

    public final void w1(l lVar) {
        this.A = lVar;
    }

    public final void x1(l lVar) {
        this.B = lVar;
    }
}
