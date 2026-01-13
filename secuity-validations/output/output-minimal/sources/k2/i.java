package k2;

import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final c f3260a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class a extends c {

        /* renamed from: a, reason: collision with root package name */
        private final View f3261a;

        a(View view) {
            this.f3261a = view;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class b extends a {

        /* renamed from: b, reason: collision with root package name */
        private View f3262b;

        b(View view) {
            super(view);
            this.f3262b = view;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class c {
        c() {
        }
    }

    public i(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3260a = new b(view);
        } else {
            this.f3260a = new a(view);
        }
    }
}
