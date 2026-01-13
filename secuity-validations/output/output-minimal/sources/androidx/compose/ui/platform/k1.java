package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class k1 implements h1 {

    /* renamed from: a, reason: collision with root package name */
    private final Matrix f654a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    private final int[] f655b = new int[2];

    @Override // androidx.compose.ui.platform.h1
    public void a(View view, float[] fArr) {
        this.f654a.reset();
        view.transformMatrixToGlobal(this.f654a);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        view.getLocationOnScreen(this.f655b);
        int[] iArr = this.f655b;
        int i5 = iArr[0];
        int i6 = iArr[1];
        view.getLocationInWindow(iArr);
        int[] iArr2 = this.f655b;
        this.f654a.postTranslate(iArr2[0] - i5, iArr2[1] - i6);
        p0.j0.b(fArr, this.f654a);
    }
}
