package androidx.compose.ui.platform;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c1 implements b1 {

    /* renamed from: b, reason: collision with root package name */
    public static final c1 f567b = new c1();

    private c1() {
    }

    @Override // androidx.compose.ui.platform.b1
    public Rect a(Activity activity) {
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!activity.isInMultiWindowMode()) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iG = y0.g(activity);
            int i5 = rect.bottom;
            if (i5 + iG == point.y) {
                rect.bottom = i5 + iG;
                return rect;
            }
            int i6 = rect.right;
            if (i6 + iG == point.x) {
                rect.right = i6 + iG;
            }
        }
        return rect;
    }
}
