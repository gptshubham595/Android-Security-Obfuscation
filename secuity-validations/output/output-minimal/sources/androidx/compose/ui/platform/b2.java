package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.Comparator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b2 {

    /* renamed from: c, reason: collision with root package name */
    private static int f557c;

    /* renamed from: a, reason: collision with root package name */
    public static final b2 f555a = new b2();

    /* renamed from: b, reason: collision with root package name */
    private static final i.j0 f556b = new i.j0(0, 1, null);

    /* renamed from: d, reason: collision with root package name */
    private static int f558d = 1;

    /* renamed from: e, reason: collision with root package name */
    private static final i.m0 f559e = i.x0.b();

    /* renamed from: f, reason: collision with root package name */
    private static final Comparator f560f = new Comparator() { // from class: androidx.compose.ui.platform.z1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b2.e((View) obj, (View) obj2);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final Comparator f561g = new Comparator() { // from class: androidx.compose.ui.platform.a2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b2.c((View) obj, (View) obj2);
        }
    };

    private b2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        i.m0 m0Var = f559e;
        Object objE = m0Var.e(view);
        v3.n.b(objE);
        Rect rect = (Rect) objE;
        Object objE2 = m0Var.e(view2);
        v3.n.b(objE2);
        Rect rect2 = (Rect) objE2;
        int i5 = rect.left - rect2.left;
        return i5 == 0 ? (rect.right - rect2.right) * f558d : i5 * f558d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        i.m0 m0Var = f559e;
        Object objE = m0Var.e(view);
        v3.n.b(objE);
        Rect rect = (Rect) objE;
        Object objE2 = m0Var.e(view2);
        v3.n.b(objE2);
        Rect rect2 = (Rect) objE2;
        int i5 = rect.top - rect2.top;
        return i5 == 0 ? rect.bottom - rect2.bottom : i5;
    }

    public final void d(View[] viewArr, ViewGroup viewGroup, boolean z4) {
        int length = viewArr.length;
        if (length < 2) {
            return;
        }
        int iD = length - f556b.d();
        for (int i5 = 0; i5 < iD; i5++) {
            f556b.k(new Rect());
        }
        for (View view : viewArr) {
            i.j0 j0Var = f556b;
            int i6 = f557c;
            f557c = i6 + 1;
            Rect rect = (Rect) j0Var.c(i6);
            view.getDrawingRect(rect);
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            f559e.w(view, rect);
        }
        j3.k.v(viewArr, f560f);
        Object objE = f559e.e(viewArr[0]);
        v3.n.b(objE);
        int iMax = ((Rect) objE).bottom;
        f558d = z4 ? -1 : 1;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            Object objE2 = f559e.e(viewArr[i8]);
            v3.n.b(objE2);
            Rect rect2 = (Rect) objE2;
            if (rect2.top >= iMax) {
                if (i8 - i7 > 1) {
                    j3.k.w(viewArr, f561g, i7, i8);
                }
                iMax = rect2.bottom;
                i7 = i8;
            } else {
                iMax = Math.max(iMax, rect2.bottom);
            }
        }
        if (length - i7 > 1) {
            j3.k.w(viewArr, f561g, i7, length);
        }
        f557c = 0;
        f559e.k();
    }
}
