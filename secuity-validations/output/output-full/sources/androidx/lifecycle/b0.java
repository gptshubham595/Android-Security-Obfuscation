package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b0 extends i {
    final /* synthetic */ c0 this$0;

    /* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
    public static final class a extends i {
        final /* synthetic */ c0 this$0;

        public a(c0 c0Var) {
            this.this$0 = c0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            p3.g.e(activity, "activity");
            this.this$0.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            p3.g.e(activity, "activity");
            c0 c0Var = this.this$0;
            int i4 = c0Var.f176d + 1;
            c0Var.f176d = i4;
            if (i4 == 1 && c0Var.f179g) {
                c0Var.f181i.d(o.ON_START);
                c0Var.f179g = false;
            }
        }
    }

    public b0(c0 c0Var) {
        this.this$0 = c0Var;
    }

    @Override // androidx.lifecycle.i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        p3.g.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i4 = g0.f190e;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            p3.g.c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((g0) fragmentFindFragmentByTag).f191d = this.this$0.f183k;
        }
    }

    @Override // androidx.lifecycle.i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        p3.g.e(activity, "activity");
        c0 c0Var = this.this$0;
        int i4 = c0Var.f177e - 1;
        c0Var.f177e = i4;
        if (i4 == 0) {
            Handler handler = c0Var.f180h;
            p3.g.b(handler);
            handler.postDelayed(c0Var.f182j, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        p3.g.e(activity, "activity");
        a0.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        p3.g.e(activity, "activity");
        c0 c0Var = this.this$0;
        int i4 = c0Var.f176d - 1;
        c0Var.f176d = i4;
        if (i4 == 0 && c0Var.f178f) {
            c0Var.f181i.d(o.ON_STOP);
            c0Var.f179g = true;
        }
    }
}
