package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f1129a = new l();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f1130b = new AtomicBoolean(false);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends g {
        @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            v3.n.e(activity, "activity");
            y.f1175n.c(activity);
        }
    }

    private l() {
    }

    public static final void a(Context context) {
        v3.n.e(context, "context");
        if (f1130b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        v3.n.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
