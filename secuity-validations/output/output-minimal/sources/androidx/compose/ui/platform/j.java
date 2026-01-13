package androidx.compose.ui.platform;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j implements i {

    /* renamed from: b, reason: collision with root package name */
    private static final a f643b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    public static final int f644c = 8;

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityManager f645a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public j(Context context) {
        Object systemService = context.getSystemService("accessibility");
        v3.n.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f645a = (AccessibilityManager) systemService;
    }
}
