package c1;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.example.sample.R;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f965e;

    public /* synthetic */ z(int i4, Object obj) {
        this.f964d = i4;
        this.f965e = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f964d) {
            case 0:
                d0 d0Var = (d0) this.f965e;
                AccessibilityManager accessibilityManager = d0Var.f688g;
                d0Var.f692k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
                accessibilityManager.addAccessibilityStateChangeListener(d0Var.f690i);
                accessibilityManager.addTouchExplorationStateChangeListener(d0Var.f691j);
                break;
            case 1:
            case 2:
                break;
            default:
                n0.e eVar = (n0.e) this.f965e;
                Context context = view.getContext();
                if (!eVar.f2255a) {
                    context.getApplicationContext().registerComponentCallbacks((n0.c) eVar.f2259e);
                    eVar.f2255a = true;
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i4 = this.f964d;
        boolean z4 = false;
        Object obj = this.f965e;
        switch (i4) {
            case 0:
                d0 d0Var = (d0) obj;
                d0Var.f693l.removeCallbacks(d0Var.K);
                AccessibilityManager accessibilityManager = d0Var.f688g;
                accessibilityManager.removeAccessibilityStateChangeListener(d0Var.f690i);
                accessibilityManager.removeTouchExplorationStateChangeListener(d0Var.f691j);
                break;
            case 1:
                b bVar = (b) obj;
                ViewParent parent = bVar.getParent();
                int i5 = h2.o.f1410l;
                Iterator it = (parent == null ? u3.b.f3121a : new u3.c(new b1.i0(8, parent))).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj2 = (ViewParent) it.next();
                        if (obj2 instanceof View) {
                            View view2 = (View) obj2;
                            p3.g.e(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z4 = true;
                            }
                        }
                    }
                }
                if (!z4) {
                    z2 z2Var = bVar.f656f;
                    if (z2Var != null) {
                        z2Var.e();
                    }
                    bVar.f656f = null;
                    bVar.requestLayout();
                    break;
                }
                break;
            case 2:
                view.removeOnAttachStateChangeListener(this);
                ((w3.a1) obj).a(null);
                break;
            default:
                n0.e eVar = (n0.e) obj;
                Context context = view.getContext();
                if (eVar.f2255a) {
                    context.getApplicationContext().unregisterComponentCallbacks((n0.c) eVar.f2259e);
                    eVar.f2255a = false;
                    break;
                }
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
