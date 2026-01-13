package m;

import android.os.Build;
import android.view.View;
import b1.d1;
import h2.m0;
import h2.q0;
import h2.y;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m extends h2.p implements Runnable, h2.d, View.OnAttachStateChangeListener {

    /* renamed from: f, reason: collision with root package name */
    public final t f2090f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2091g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2092h;

    /* renamed from: i, reason: collision with root package name */
    public q0 f2093i;

    public m(t tVar) {
        super(!tVar.f2125r ? 1 : 0);
        this.f2090f = tVar;
    }

    @Override // h2.d
    public final q0 a(View view, q0 q0Var) {
        this.f2093i = q0Var;
        t tVar = this.f2090f;
        r rVar = tVar.f2123p;
        m0 m0Var = q0Var.f1419a;
        rVar.f(a.a.J(m0Var.f(8)));
        if (this.f2091g) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f2092h) {
            tVar.f2124q.f(a.a.J(m0Var.f(8)));
            t.a(tVar, q0Var);
        }
        return tVar.f2125r ? q0.f1418b : q0Var;
    }

    @Override // h2.p
    public final void b(y yVar) {
        this.f2091g = false;
        this.f2092h = false;
        q0 q0Var = this.f2093i;
        if (yVar.f1444a.b() != 0 && q0Var != null) {
            m0 m0Var = q0Var.f1419a;
            t tVar = this.f2090f;
            tVar.f2124q.f(a.a.J(m0Var.f(8)));
            tVar.f2123p.f(a.a.J(m0Var.f(8)));
            t.a(tVar, q0Var);
        }
        this.f2093i = null;
    }

    @Override // h2.p
    public final void c(y yVar) {
        this.f2091g = true;
        this.f2092h = true;
    }

    @Override // h2.p
    public final q0 d(q0 q0Var, List list) {
        t tVar = this.f2090f;
        t.a(tVar, q0Var);
        return tVar.f2125r ? q0.f1418b : q0Var;
    }

    @Override // h2.p
    public final d1 e(y yVar, d1 d1Var) {
        this.f2091g = false;
        return d1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2091g) {
            this.f2091g = false;
            this.f2092h = false;
            q0 q0Var = this.f2093i;
            if (q0Var != null) {
                t tVar = this.f2090f;
                tVar.f2124q.f(a.a.J(q0Var.f1419a.f(8)));
                t.a(tVar, q0Var);
                this.f2093i = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
