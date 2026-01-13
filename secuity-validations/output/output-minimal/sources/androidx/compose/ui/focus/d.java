package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.focus.c;
import androidx.compose.ui.platform.AndroidComposeView;
import w0.a;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final o0.g a(View view, View view2) {
        c.a aVar = c.f184a;
        view.getLocationInWindow(aVar.a());
        int i5 = aVar.a()[0];
        int i6 = aVar.a()[1];
        view2.getLocationInWindow(aVar.a());
        float f5 = i5 - aVar.a()[0];
        float f6 = i6 - aVar.a()[1];
        return new o0.g(f5, f6, view.getWidth() + f5, view.getHeight() + f6);
    }

    public static final boolean b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer c(int i5) {
        b.a aVar = b.f174b;
        if (b.l(i5, aVar.h())) {
            return 33;
        }
        if (b.l(i5, aVar.a())) {
            return 130;
        }
        if (b.l(i5, aVar.d())) {
            return 17;
        }
        if (b.l(i5, aVar.g())) {
            return 66;
        }
        if (b.l(i5, aVar.e())) {
            return 2;
        }
        return b.l(i5, aVar.f()) ? 1 : null;
    }

    public static final b d(int i5) {
        if (i5 == 1) {
            return b.i(b.f174b.f());
        }
        if (i5 == 2) {
            return b.i(b.f174b.e());
        }
        if (i5 == 17) {
            return b.i(b.f174b.d());
        }
        if (i5 == 33) {
            return b.i(b.f174b.h());
        }
        if (i5 == 66) {
            return b.i(b.f174b.g());
        }
        if (i5 != 130) {
            return null;
        }
        return b.i(b.f174b.a());
    }

    public static final b e(KeyEvent keyEvent) {
        long jA = w0.d.a(keyEvent);
        a.C0092a c0092a = w0.a.f5698a;
        if (w0.a.p(jA, c0092a.j())) {
            return b.i(b.f174b.f());
        }
        if (w0.a.p(jA, c0092a.i())) {
            return b.i(b.f174b.e());
        }
        if (w0.a.p(jA, c0092a.n())) {
            return b.i(w0.d.c(keyEvent) ? b.f174b.f() : b.f174b.e());
        }
        if (w0.a.p(jA, c0092a.e())) {
            return b.i(b.f174b.g());
        }
        if (w0.a.p(jA, c0092a.d())) {
            return b.i(b.f174b.d());
        }
        if (w0.a.p(jA, c0092a.f()) || w0.a.p(jA, c0092a.m())) {
            return b.i(b.f174b.h());
        }
        if (w0.a.p(jA, c0092a.c()) || w0.a.p(jA, c0092a.l())) {
            return b.i(b.f174b.a());
        }
        if (w0.a.p(jA, c0092a.b()) || w0.a.p(jA, c0092a.g()) || w0.a.p(jA, c0092a.k())) {
            return b.i(b.f174b.b());
        }
        if (w0.a.p(jA, c0092a.a()) || w0.a.p(jA, c0092a.h())) {
            return b.i(b.f174b.c());
        }
        return null;
    }

    public static final s f(int i5) {
        if (i5 == 0) {
            return s.f6144m;
        }
        if (i5 != 1) {
            return null;
        }
        return s.f6145n;
    }
}
