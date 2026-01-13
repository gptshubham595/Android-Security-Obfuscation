package c1;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i2 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f724a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f724a) {
            case 0:
                p3.g.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                b1.c.i(view);
                throw null;
            default:
                if (!(view instanceof q0.l) || (outline2 = ((q0.l) view).f2637h) == null) {
                    return;
                }
                outline.set(outline2);
                return;
        }
    }
}
