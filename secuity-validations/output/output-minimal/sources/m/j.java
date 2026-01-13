package m;

import android.os.Build;
import android.view.View;
import java.util.List;
import k2.c0;
import k2.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class j extends o.b implements Runnable, k2.f, View.OnAttachStateChangeListener {

    /* renamed from: o, reason: collision with root package name */
    private final r f3471o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f3472p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3473q;

    /* renamed from: r, reason: collision with root package name */
    private c0 f3474r;

    public j(r rVar) {
        super(!rVar.c() ? 1 : 0);
        this.f3471o = rVar;
    }

    @Override // k2.f
    public c0 a(View view, c0 c0Var) {
        this.f3474r = c0Var;
        this.f3471o.i(c0Var);
        if (this.f3472p) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f3473q) {
            this.f3471o.h(c0Var);
            r.g(this.f3471o, c0Var, 0, 2, null);
        }
        return this.f3471o.c() ? c0.f3211b : c0Var;
    }

    @Override // k2.o.b
    public void c(k2.o oVar) {
        this.f3472p = false;
        this.f3473q = false;
        c0 c0Var = this.f3474r;
        if (oVar.b() != 0 && c0Var != null) {
            this.f3471o.h(c0Var);
            this.f3471o.i(c0Var);
            r.g(this.f3471o, c0Var, 0, 2, null);
        }
        this.f3474r = null;
        super.c(oVar);
    }

    @Override // k2.o.b
    public void d(k2.o oVar) {
        this.f3472p = true;
        this.f3473q = true;
        super.d(oVar);
    }

    @Override // k2.o.b
    public c0 e(c0 c0Var, List list) {
        r.g(this.f3471o, c0Var, 0, 2, null);
        return this.f3471o.c() ? c0.f3211b : c0Var;
    }

    @Override // k2.o.b
    public o.a f(k2.o oVar, o.a aVar) {
        this.f3472p = false;
        return super.f(oVar, aVar);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f3472p) {
            this.f3472p = false;
            this.f3473q = false;
            c0 c0Var = this.f3474r;
            if (c0Var != null) {
                this.f3471o.h(c0Var);
                r.g(this.f3471o, c0Var, 0, 2, null);
                this.f3474r = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
