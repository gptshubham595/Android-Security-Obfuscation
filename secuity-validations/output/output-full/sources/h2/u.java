package h2;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import b1.d1;
import com.example.sample.R;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u extends x {

    /* renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f1429e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    public static final o2.a f1430f = new o2.a(o2.a.f2446c);

    /* renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f1431g = new DecelerateInterpolator(1.5f);

    /* renamed from: h, reason: collision with root package name */
    public static final AccelerateInterpolator f1432h = new AccelerateInterpolator(1.5f);

    public static void f(View view, y yVar) {
        p pVarK = k(view);
        if (pVarK != null) {
            pVarK.b(yVar);
            if (pVarK.f1412e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                f(viewGroup.getChildAt(i4), yVar);
            }
        }
    }

    public static void g(View view, y yVar, q0 q0Var, boolean z4) {
        p pVarK = k(view);
        if (pVarK != null) {
            pVarK.f1411d = q0Var;
            if (!z4) {
                pVarK.c(yVar);
                z4 = pVarK.f1412e == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                g(viewGroup.getChildAt(i4), yVar, q0Var, z4);
            }
        }
    }

    public static void h(View view, q0 q0Var, List list) {
        p pVarK = k(view);
        if (pVarK != null) {
            q0Var = pVarK.d(q0Var, list);
            if (pVarK.f1412e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                h(viewGroup.getChildAt(i4), q0Var, list);
            }
        }
    }

    public static void i(View view, y yVar, d1 d1Var) {
        p pVarK = k(view);
        if (pVarK != null) {
            pVarK.e(yVar, d1Var);
            if (pVarK.f1412e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                i(viewGroup.getChildAt(i4), yVar, d1Var);
            }
        }
    }

    public static WindowInsets j(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static p k(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof t) {
            return ((t) tag).f1427a;
        }
        return null;
    }
}
