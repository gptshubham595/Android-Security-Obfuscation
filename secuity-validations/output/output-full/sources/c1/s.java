package c1;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f817e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f818f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(w wVar, int i4) {
        super(1);
        this.f817e = i4;
        this.f818f = wVar;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        l0.b bVar;
        boolean zRequestFocus;
        switch (this.f817e) {
            case 0:
                KeyEvent keyEvent = ((u0.b) obj).f3071a;
                long jA = o.d.a(keyEvent.getKeyCode());
                if (u0.a.a(jA, u0.a.f3057b)) {
                    bVar = new l0.b(2);
                } else if (u0.a.a(jA, u0.a.f3058c)) {
                    bVar = new l0.b(1);
                } else if (u0.a.a(jA, u0.a.f3064i)) {
                    bVar = new l0.b(keyEvent.isShiftPressed() ? 2 : 1);
                } else {
                    bVar = u0.a.a(jA, u0.a.f3062g) ? new l0.b(4) : u0.a.a(jA, u0.a.f3061f) ? new l0.b(3) : (u0.a.a(jA, u0.a.f3059d) || u0.a.a(jA, u0.a.f3067l)) ? new l0.b(5) : (u0.a.a(jA, u0.a.f3060e) || u0.a.a(jA, u0.a.f3068m)) ? new l0.b(6) : (u0.a.a(jA, u0.a.f3063h) || u0.a.a(jA, u0.a.f3065j) || u0.a.a(jA, u0.a.f3069n)) ? new l0.b(7) : (u0.a.a(jA, u0.a.f3056a) || u0.a.a(jA, u0.a.f3066k)) ? new l0.b(8) : null;
                }
                if (bVar != null) {
                    int i4 = bVar.f1882a;
                    if (keyEvent.getAction() == 0) {
                        Integer num = i4 == 5 ? 33 : i4 == 6 ? 130 : i4 == 3 ? 17 : i4 == 4 ? 66 : i4 == 1 ? 2 : i4 == 2 ? 1 : null;
                        w wVar = this.f818f;
                        m0.c embeddedViewFocusRect = wVar.getEmbeddedViewFocusRect();
                        Boolean boolE = ((l0.h) wVar.getFocusOwner()).e(i4, embeddedViewFocusRect, new q(bVar, 4));
                        if (boolE != null ? boolE.booleanValue() : true) {
                            return Boolean.TRUE;
                        }
                        if (!(i4 == 1 || i4 == 2)) {
                            return Boolean.FALSE;
                        }
                        if (num != null) {
                            int iIntValue = num.intValue();
                            Object obj2 = s1.f824f.get();
                            p3.g.b(obj2);
                            s1 s1Var = (s1) obj2;
                            View viewB = wVar;
                            while (true) {
                                if (viewB != null) {
                                    View rootView = wVar.getRootView();
                                    p3.g.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                                    viewB = s1Var.b((ViewGroup) rootView, viewB, iIntValue);
                                    if (viewB != null) {
                                        if (!viewB.equals(wVar)) {
                                            for (ViewParent parent = viewB.getParent(); parent != null; parent = parent.getParent()) {
                                                if (parent == wVar) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    viewB = null;
                                }
                            }
                            if (p3.g.a(viewB, wVar)) {
                                viewB = null;
                            }
                            if (viewB != null) {
                                Rect rect = embeddedViewFocusRect != null ? new Rect((int) embeddedViewFocusRect.f2137a, (int) embeddedViewFocusRect.f2138b, (int) embeddedViewFocusRect.f2139c, (int) embeddedViewFocusRect.f2140d) : null;
                                if (rect == null) {
                                    throw new IllegalStateException("Invalid rect");
                                }
                                View rootView2 = wVar.getRootView();
                                p3.g.c(rootView2, "null cannot be cast to non-null type android.view.ViewGroup");
                                ViewGroup viewGroup = (ViewGroup) rootView2;
                                viewGroup.offsetDescendantRectToMyCoords(wVar, rect);
                                viewGroup.offsetRectIntoDescendantCoords(viewB, rect);
                                if (viewB instanceof ViewGroup) {
                                    ViewGroup viewGroup2 = (ViewGroup) viewB;
                                    if (viewGroup2.isFocused()) {
                                        zRequestFocus = true;
                                    } else if (viewGroup2.isFocusable() && !viewGroup2.hasFocus()) {
                                        zRequestFocus = viewGroup2.requestFocus(num.intValue(), rect);
                                    } else if (viewB instanceof w) {
                                        zRequestFocus = ((w) viewB).requestFocus(num.intValue(), rect);
                                    } else {
                                        View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup2, rect, num.intValue());
                                        int iIntValue2 = num.intValue();
                                        zRequestFocus = viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(iIntValue2, rect) : viewGroup2.requestFocus(iIntValue2, rect);
                                    }
                                } else {
                                    zRequestFocus = viewB.requestFocus(num.intValue(), rect);
                                }
                                if (zRequestFocus) {
                                    return Boolean.TRUE;
                                }
                            }
                        }
                        if (!((l0.h) wVar.getFocusOwner()).b(i4, false, false)) {
                            return Boolean.TRUE;
                        }
                        Boolean boolE2 = ((l0.h) wVar.getFocusOwner()).e(i4, null, new q(bVar, 3));
                        return Boolean.valueOf(boolE2 != null ? boolE2.booleanValue() : true);
                    }
                }
                return Boolean.FALSE;
            default:
                o3.a aVar = (o3.a) obj;
                w wVar2 = this.f818f;
                Handler handler = wVar2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = wVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new v(aVar, 0));
                    }
                }
                return d3.n.f1059a;
        }
    }
}
