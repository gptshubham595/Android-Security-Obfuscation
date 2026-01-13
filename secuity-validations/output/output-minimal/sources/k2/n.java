package k2;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a {
        static void a(Window window, boolean z4) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z4 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class b {
        static void a(Window window, boolean z4) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z4 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z4);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class c {
        static void a(Window window, boolean z4) {
            window.setDecorFitsSystemWindows(z4);
        }
    }

    public static void a(Window window, boolean z4) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            c.a(window, z4);
        } else if (i5 >= 30) {
            b.a(window, z4);
        } else {
            a.a(window, z4);
        }
    }
}
