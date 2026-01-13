package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.k;
import androidx.lifecycle.y;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class w implements o {

    /* renamed from: u, reason: collision with root package name */
    public static final b f1161u = new b(null);

    /* renamed from: v, reason: collision with root package name */
    private static final w f1162v = new w();

    /* renamed from: m, reason: collision with root package name */
    private int f1163m;

    /* renamed from: n, reason: collision with root package name */
    private int f1164n;

    /* renamed from: q, reason: collision with root package name */
    private Handler f1167q;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1165o = true;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1166p = true;

    /* renamed from: r, reason: collision with root package name */
    private final p f1168r = new p(this);

    /* renamed from: s, reason: collision with root package name */
    private final Runnable f1169s = new Runnable() { // from class: androidx.lifecycle.v
        @Override // java.lang.Runnable
        public final void run() {
            w.k(this.f1160m);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    private final y.a f1170t = new d();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1171a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            v3.n.e(activity, "activity");
            v3.n.e(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        public final o a() {
            return w.f1162v;
        }

        public final void b(Context context) {
            v3.n.e(context, "context");
            w.f1162v.j(context);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends g {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a extends g {
            final /* synthetic */ w this$0;

            a(w wVar) {
                this.this$0 = wVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                v3.n.e(activity, "activity");
                this.this$0.g();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                v3.n.e(activity, "activity");
                this.this$0.h();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            v3.n.e(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                y.f1175n.b(activity).e(w.this.f1170t);
            }
        }

        @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            v3.n.e(activity, "activity");
            w.this.e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            v3.n.e(activity, "activity");
            a.a(activity, new a(w.this));
        }

        @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            v3.n.e(activity, "activity");
            w.this.i();
        }
    }

    private w() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(w wVar) {
        wVar.l();
        wVar.m();
    }

    public final void e() {
        int i5 = this.f1164n - 1;
        this.f1164n = i5;
        if (i5 == 0) {
            Handler handler = this.f1167q;
            v3.n.b(handler);
            handler.postDelayed(this.f1169s, 700L);
        }
    }

    @Override // androidx.lifecycle.o
    public k f() {
        return this.f1168r;
    }

    public final void g() {
        int i5 = this.f1164n + 1;
        this.f1164n = i5;
        if (i5 == 1) {
            if (this.f1165o) {
                this.f1168r.h(k.a.ON_RESUME);
                this.f1165o = false;
            } else {
                Handler handler = this.f1167q;
                v3.n.b(handler);
                handler.removeCallbacks(this.f1169s);
            }
        }
    }

    public final void h() {
        int i5 = this.f1163m + 1;
        this.f1163m = i5;
        if (i5 == 1 && this.f1166p) {
            this.f1168r.h(k.a.ON_START);
            this.f1166p = false;
        }
    }

    public final void i() {
        this.f1163m--;
        m();
    }

    public final void j(Context context) {
        v3.n.e(context, "context");
        this.f1167q = new Handler();
        this.f1168r.h(k.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        v3.n.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void l() {
        if (this.f1164n == 0) {
            this.f1165o = true;
            this.f1168r.h(k.a.ON_PAUSE);
        }
    }

    public final void m() {
        if (this.f1163m == 0 && this.f1165o) {
            this.f1168r.h(k.a.ON_STOP);
            this.f1166p = true;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d implements y.a {
        d() {
        }

        @Override // androidx.lifecycle.y.a
        public void b() {
            w.this.g();
        }

        @Override // androidx.lifecycle.y.a
        public void c() {
            w.this.h();
        }

        @Override // androidx.lifecycle.y.a
        public void a() {
        }
    }
}
