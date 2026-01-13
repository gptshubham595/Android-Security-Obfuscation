package p0;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class g0 implements d1 {

    /* renamed from: f, reason: collision with root package name */
    public static final c f4011f = new c(null);

    /* renamed from: g, reason: collision with root package name */
    private static boolean f4012g = true;

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f4013a;

    /* renamed from: c, reason: collision with root package name */
    private androidx.compose.ui.graphics.layer.view.a f4015c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4016d;

    /* renamed from: b, reason: collision with root package name */
    private final Object f4014b = new Object();

    /* renamed from: e, reason: collision with root package name */
    private final ComponentCallbacks2 f4017e = new a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            g0.this.i(view.getContext());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            g0.this.j(view.getContext());
            g0.this.f();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c {
        public /* synthetic */ c(v3.h hVar) {
            this();
        }

        private c() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final d f4020a = new d();

        private d() {
        }

        public static final long a(View view) {
            return view.getUniqueDrawingId();
        }
    }

    public g0(ViewGroup viewGroup) {
        this.f4013a = viewGroup;
        if (viewGroup.isAttachedToWindow()) {
            i(viewGroup.getContext());
        }
        viewGroup.addOnAttachStateChangeListener(new b());
    }

    private final long g(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.a(view);
        }
        return -1L;
    }

    private final androidx.compose.ui.graphics.layer.view.a h(ViewGroup viewGroup) {
        androidx.compose.ui.graphics.layer.view.a aVar = this.f4015c;
        if (aVar != null) {
            return aVar;
        }
        androidx.compose.ui.graphics.layer.view.b bVar = new androidx.compose.ui.graphics.layer.view.b(viewGroup.getContext());
        viewGroup.addView(bVar);
        this.f4015c = bVar;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(Context context) {
        if (this.f4016d) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(this.f4017e);
        this.f4016d = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(Context context) {
        if (this.f4016d) {
            context.getApplicationContext().unregisterComponentCallbacks(this.f4017e);
            this.f4016d = false;
        }
    }

    @Override // p0.d1
    public void a(s0.c cVar) {
        synchronized (this.f4014b) {
            cVar.H();
            i3.x xVar = i3.x.f2830a;
        }
    }

    @Override // p0.d1
    public s0.c b() {
        s0.d j0Var;
        s0.c cVar;
        synchronized (this.f4014b) {
            try {
                long jG = g(this.f4013a);
                if (Build.VERSION.SDK_INT >= 29) {
                    j0Var = new s0.i0(jG, null, null, 6, null);
                } else if (f4012g) {
                    try {
                        j0Var = new s0.f(this.f4013a, jG, null, null, 12, null);
                    } catch (Throwable unused) {
                        f4012g = false;
                        j0Var = new s0.j0(h(this.f4013a), jG, null, null, 12, null);
                    }
                } else {
                    j0Var = new s0.j0(h(this.f4013a), jG, null, null, 12, null);
                }
                cVar = new s0.c(j0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i5) {
            if (i5 >= 40) {
                g0.this.f();
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
    }
}
