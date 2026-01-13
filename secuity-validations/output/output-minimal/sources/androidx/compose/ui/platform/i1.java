package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i1 implements h1 {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f637a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f638b;

    public /* synthetic */ i1(float[] fArr, v3.h hVar) {
        this(fArr);
    }

    private final void b(float[] fArr, Matrix matrix) {
        p0.j0.b(this.f637a, matrix);
        m0.i(fArr, this.f637a);
    }

    private final void c(float[] fArr, float f5, float f6) {
        m0.j(fArr, f5, f6, this.f637a);
    }

    private final void d(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            d((View) parent, fArr);
            c(fArr, -view.getScrollX(), -view.getScrollY());
            c(fArr, view.getLeft(), view.getTop());
        } else {
            view.getLocationInWindow(this.f638b);
            c(fArr, -view.getScrollX(), -view.getScrollY());
            c(fArr, r0[0], r0[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        b(fArr, matrix);
    }

    @Override // androidx.compose.ui.platform.h1
    public void a(View view, float[] fArr) {
        p0.g1.h(fArr);
        d(view, fArr);
    }

    private i1(float[] fArr) {
        this.f637a = fArr;
        this.f638b = new int[2];
    }
}
