package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f636a = new i0();

    private i0() {
    }

    public final void a(View view, x0.s sVar) {
        PointerIcon pointerIconB = b(view.getContext(), sVar);
        if (v3.n.a(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }

    public final PointerIcon b(Context context, x0.s sVar) {
        return sVar instanceof x0.a ? PointerIcon.getSystemIcon(context, ((x0.a) sVar).a()) : PointerIcon.getSystemIcon(context, 1000);
    }
}
