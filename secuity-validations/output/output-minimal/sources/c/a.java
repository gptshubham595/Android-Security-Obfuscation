package c;

import a3.m;
import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.o1;
import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import b.o;
import u3.p;
import v.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f1388a = new ViewGroup.LayoutParams(-2, -2);

    public static final void a(o oVar, x xVar, p pVar) {
        View childAt = ((ViewGroup) oVar.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        o1 o1Var = childAt instanceof o1 ? (o1) childAt : null;
        if (o1Var != null) {
            o1Var.setParentCompositionContext(xVar);
            o1Var.setContent(pVar);
            return;
        }
        o1 o1Var2 = new o1(oVar, null, 0, 6, null);
        o1Var2.setParentCompositionContext(xVar);
        o1Var2.setContent(pVar);
        c(oVar);
        oVar.setContentView(o1Var2, f1388a);
    }

    public static /* synthetic */ void b(o oVar, x xVar, p pVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            xVar = null;
        }
        a(oVar, xVar, pVar);
    }

    private static final void c(o oVar) {
        View decorView = oVar.getWindow().getDecorView();
        if (o0.a(decorView) == null) {
            o0.b(decorView, oVar);
        }
        if (p0.a(decorView) == null) {
            p0.b(decorView, oVar);
        }
        if (m.a(decorView) == null) {
            m.b(decorView, oVar);
        }
    }
}
