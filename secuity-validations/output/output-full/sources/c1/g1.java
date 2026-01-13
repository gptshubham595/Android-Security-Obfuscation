package c1;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g1 implements f1 {

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f721d = new Matrix();

    /* renamed from: e, reason: collision with root package name */
    public final int[] f722e = new int[2];

    @Override // c1.f1
    public void e(View view, float[] fArr) {
        Matrix matrix = this.f721d;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f722e;
        view.getLocationOnScreen(iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i4, iArr[1] - i5);
        n0.v.l(fArr, matrix);
    }
}
