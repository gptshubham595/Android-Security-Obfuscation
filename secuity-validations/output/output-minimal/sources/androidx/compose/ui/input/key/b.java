package androidx.compose.ui.input.key;

import android.view.KeyEvent;
import i0.k;
import u3.l;
import w0.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b extends k.c implements e {
    private l A;
    private l B;

    public b(l lVar, l lVar2) {
        this.A = lVar;
        this.B = lVar2;
    }

    @Override // w0.e
    public boolean G(KeyEvent keyEvent) {
        l lVar = this.B;
        if (lVar != null) {
            return ((Boolean) lVar.i(w0.b.a(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // w0.e
    public boolean r0(KeyEvent keyEvent) {
        l lVar = this.A;
        if (lVar != null) {
            return ((Boolean) lVar.i(w0.b.a(keyEvent))).booleanValue();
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
