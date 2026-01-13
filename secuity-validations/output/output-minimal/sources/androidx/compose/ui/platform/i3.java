package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.platform.i3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface i3 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f640a = a.f641a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f641a = new a();

        /* renamed from: b, reason: collision with root package name */
        private static final i3 f642b = new i3() { // from class: androidx.compose.ui.platform.h3
            @Override // androidx.compose.ui.platform.i3
            public final v.f3 a(View view) {
                return i3.a.b(view);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final v.f3 b(View view) {
            return k3.c(view, null, null, 3, null);
        }

        public final i3 c() {
            return f642b;
        }
    }

    v.f3 a(View view);
}
