package androidx.compose.ui.platform;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
interface b1 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f553a = a.f554a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f554a = new a();

        private a() {
        }

        public final b1 a() {
            int i5 = Build.VERSION.SDK_INT;
            return i5 >= 30 ? f1.f624b : i5 >= 29 ? e1.f618b : i5 >= 28 ? d1.f591b : c1.f567b;
        }
    }

    Rect a(Activity activity);
}
