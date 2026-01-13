package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    private static u3.l f705a = a.f706n;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(View view, View view2) {
        if (v3.n.a(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    private static final float f(float[] fArr, int i5, float[] fArr2, int i6) {
        int i7 = i5 * 4;
        return (fArr[i7] * fArr2[i6]) + (fArr[i7 + 1] * fArr2[4 + i6]) + (fArr[i7 + 2] * fArr2[8 + i6]) + (fArr[i7 + 3] * fArr2[12 + i6]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1.d g(View view) {
        g1.e.c(view, 1);
        return g1.e.b(view);
    }

    public static final u3.l h() {
        return f705a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(float[] fArr, float[] fArr2) {
        float f5 = f(fArr2, 0, fArr, 0);
        float f6 = f(fArr2, 0, fArr, 1);
        float f7 = f(fArr2, 0, fArr, 2);
        float f8 = f(fArr2, 0, fArr, 3);
        float f9 = f(fArr2, 1, fArr, 0);
        float f10 = f(fArr2, 1, fArr, 1);
        float f11 = f(fArr2, 1, fArr, 2);
        float f12 = f(fArr2, 1, fArr, 3);
        float f13 = f(fArr2, 2, fArr, 0);
        float f14 = f(fArr2, 2, fArr, 1);
        float f15 = f(fArr2, 2, fArr, 2);
        float f16 = f(fArr2, 2, fArr, 3);
        float f17 = f(fArr2, 3, fArr, 0);
        float f18 = f(fArr2, 3, fArr, 1);
        float f19 = f(fArr2, 3, fArr, 2);
        float f20 = f(fArr2, 3, fArr, 3);
        fArr[0] = f5;
        fArr[1] = f6;
        fArr[2] = f7;
        fArr[3] = f8;
        fArr[4] = f9;
        fArr[5] = f10;
        fArr[6] = f11;
        fArr[7] = f12;
        fArr[8] = f13;
        fArr[9] = f14;
        fArr[10] = f15;
        fArr[11] = f16;
        fArr[12] = f17;
        fArr[13] = f18;
        fArr[14] = f19;
        fArr[15] = f20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(float[] fArr, float f5, float f6, float[] fArr2) {
        p0.g1.h(fArr2);
        p0.g1.m(fArr2, f5, f6, 0.0f, 4, null);
        i(fArr, fArr2);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f706n = new a();

        a() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final r1.z i(r1.z zVar) {
            return zVar;
        }
    }
}
