package l2;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a {
        static void a(AccessibilityEvent accessibilityEvent, boolean z4) {
            accessibilityEvent.setAccessibilityDataSensitive(z4);
        }
    }

    public static void a(AccessibilityEvent accessibilityEvent, boolean z4) {
        if (Build.VERSION.SDK_INT >= 34) {
            a.a(accessibilityEvent, z4);
        }
    }
}
