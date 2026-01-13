package k2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import l2.v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f3206c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f3207a;

    /* renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f3208b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: k2.a$a, reason: collision with other inner class name */
    static final class C0056a extends View.AccessibilityDelegate {

        /* renamed from: a, reason: collision with root package name */
        final a f3209a;

        C0056a(a aVar) {
            this.f3209a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f3209a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            l2.w wVarB = this.f3209a.b(view);
            if (wVarB != null) {
                return (AccessibilityNodeProvider) wVarB.e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3209a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            l2.v vVarU0 = l2.v.U0(accessibilityNodeInfo);
            vVarU0.I0(k.j(view));
            vVarU0.w0(k.i(view));
            vVarU0.C0(k.f(view));
            vVarU0.L0(k.h(view));
            this.f3209a.g(view, vVarU0);
            vVarU0.e(accessibilityNodeInfo.getText(), view);
            List listC = a.c(view);
            for (int i5 = 0; i5 < listC.size(); i5++) {
                vVarU0.b((v.a) listC.get(i5));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3209a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f3209a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i5, Bundle bundle) {
            return this.f3209a.j(view, i5, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i5) {
            this.f3209a.l(view, i5);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f3209a.m(view, accessibilityEvent);
        }
    }

    public a() {
        this(f3206c);
    }

    static List c(View view) {
        List list = (List) view.getTag(b2.a.H);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrQ = l2.v.q(view.createAccessibilityNodeInfo().getText());
            for (int i5 = 0; clickableSpanArrQ != null && i5 < clickableSpanArrQ.length; i5++) {
                if (clickableSpan.equals(clickableSpanArrQ[i5])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i5, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(b2.a.I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i5)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3207a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public l2.w b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f3207a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new l2.w(accessibilityNodeProvider);
        }
        return null;
    }

    View.AccessibilityDelegate d() {
        return this.f3208b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f3207a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, l2.v vVar) {
        this.f3207a.onInitializeAccessibilityNodeInfo(view, vVar.T0());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f3207a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3207a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i5, Bundle bundle) {
        List listC = c(view);
        boolean zPerformAccessibilityAction = false;
        int i6 = 0;
        while (true) {
            if (i6 >= listC.size()) {
                break;
            }
            v.a aVar = (v.a) listC.get(i6);
            if (aVar.a() == i5) {
                zPerformAccessibilityAction = aVar.c(view, bundle);
                break;
            }
            i6++;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f3207a.performAccessibilityAction(view, i5, bundle);
        }
        return (zPerformAccessibilityAction || i5 != b2.a.f1346a || bundle == null) ? zPerformAccessibilityAction : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i5) {
        this.f3207a.sendAccessibilityEvent(view, i5);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f3207a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3207a = accessibilityDelegate;
        this.f3208b = new C0056a(this);
    }
}
