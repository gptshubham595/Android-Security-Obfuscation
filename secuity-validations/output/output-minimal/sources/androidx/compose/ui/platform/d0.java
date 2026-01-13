package androidx.compose.ui.platform;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d0 implements ViewTranslationCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f590a = new d0();

    private d0() {
    }

    public boolean onClearTranslation(View view) {
        v3.n.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ((AndroidComposeView) view).getContentCaptureManager$ui_release().w();
        return true;
    }

    public boolean onHideTranslation(View view) {
        v3.n.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ((AndroidComposeView) view).getContentCaptureManager$ui_release().y();
        return true;
    }

    public boolean onShowTranslation(View view) {
        v3.n.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ((AndroidComposeView) view).getContentCaptureManager$ui_release().B();
        return true;
    }
}
