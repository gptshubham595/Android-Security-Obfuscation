package r1;

import android.view.inputmethod.CursorAnchorInfo;
import n1.k2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f4401a = new i();

    private i() {
    }

    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, k2 k2Var, o0.g gVar) {
        int iQ;
        int iQ2;
        if (!gVar.k() && (iQ = k2Var.q(gVar.h())) <= (iQ2 = k2Var.q(gVar.c()))) {
            while (true) {
                builder.addVisibleLineBounds(k2Var.r(iQ), k2Var.u(iQ), k2Var.s(iQ), k2Var.l(iQ));
                if (iQ == iQ2) {
                    break;
                }
                iQ++;
            }
        }
        return builder;
    }
}
