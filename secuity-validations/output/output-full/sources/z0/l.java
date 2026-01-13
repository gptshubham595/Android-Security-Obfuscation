package z0;

import android.os.Build;
import android.view.View;
import b1.d1;
import java.util.List;
import v.e1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l extends h2.p implements Runnable, h2.d, View.OnAttachStateChangeListener {

    /* renamed from: f, reason: collision with root package name */
    public boolean f3883f;

    /* renamed from: g, reason: collision with root package name */
    public int f3884g;

    /* renamed from: h, reason: collision with root package name */
    public h2.q0 f3885h;

    /* renamed from: i, reason: collision with root package name */
    public final i.f0 f3886i;

    /* renamed from: j, reason: collision with root package name */
    public final e1 f3887j;

    /* renamed from: k, reason: collision with root package name */
    public final i.b0 f3888k;

    /* renamed from: l, reason: collision with root package name */
    public final f0.u f3889l;

    public l() {
        super(1);
        i.f0 f0Var = new i.f0(9);
        p0.f3922a.getClass();
        f0Var.l(o0.f3906b, new r0("caption bar"));
        f0Var.l(o0.f3907c, new r0("display cutout"));
        f0Var.l(o0.f3908d, new r0("ime"));
        f0Var.l(o0.f3909e, new r0("mandatory system gestures"));
        f0Var.l(o0.f3910f, new r0("navigation bars"));
        f0Var.l(o0.f3911g, new r0("status bars"));
        f0Var.l(o0.f3912h, new r0("system gestures"));
        f0Var.l(o0.f3913i, new r0("tappable element"));
        f0Var.l(o0.f3914j, new r0("waterfall"));
        this.f3886i = f0Var;
        this.f3887j = new e1(0);
        this.f3888k = new i.b0(4);
        this.f3889l = new f0.u();
    }

    @Override // h2.d
    public final h2.q0 a(View view, h2.q0 q0Var) {
        if (this.f3883f) {
            this.f3885h = q0Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return q0Var;
            }
        } else if (this.f3884g == 0) {
            f(q0Var);
        }
        return q0Var;
    }

    @Override // h2.p
    public final void b(h2.y yVar) {
        boolean z4 = false;
        this.f3883f = false;
        int iD = yVar.f1444a.d();
        this.f3884g &= ~iD;
        this.f3885h = null;
        p0 p0Var = (p0) androidx.compose.ui.layout.a.f151c.b(iD);
        if (p0Var != null) {
            Object objG = this.f3886i.g(p0Var);
            p3.g.b(objG);
            r0 r0Var = (r0) objG;
            r0Var.f3937c.g(0.0f);
            r0Var.f3939e.g(1.0f);
            r0Var.f3938d.g(0L);
            r0Var.f3937c.g(0.0f);
            r0Var.f3936b.setValue(Boolean.FALSE);
            r0Var.f3944j = -1L;
            r0Var.f3945k = -1L;
            e1 e1Var = this.f3887j;
            e1Var.h(e1Var.g() + 1);
            synchronized (f0.p.f1209c) {
                i.g0 g0Var = f0.p.f1216j.f1151h;
                if (g0Var != null) {
                    if (g0Var.h()) {
                        z4 = true;
                    }
                }
            }
            if (z4) {
                f0.p.a();
            }
        }
    }

    @Override // h2.p
    public final void c(h2.y yVar) {
        this.f3883f = true;
    }

    @Override // h2.p
    public final h2.q0 d(h2.q0 q0Var, List list) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            h2.y yVar = (h2.y) list.get(i4);
            p0 p0Var = (p0) androidx.compose.ui.layout.a.f151c.b(yVar.f1444a.d());
            if (p0Var != null) {
                Object objG = this.f3886i.g(p0Var);
                p3.g.b(objG);
                r0 r0Var = (r0) objG;
                if (((Boolean) r0Var.f3936b.getValue()).booleanValue()) {
                    h2.x xVar = yVar.f1444a;
                    r0Var.f3937c.g(xVar.c());
                    r0Var.f3939e.g(xVar.a());
                    r0Var.f3938d.g(xVar.b());
                }
            }
        }
        f(q0Var);
        return q0Var;
    }

    @Override // h2.p
    public final d1 e(h2.y yVar, d1 d1Var) {
        h2.q0 q0Var = this.f3885h;
        boolean z4 = false;
        this.f3883f = false;
        this.f3885h = null;
        if (yVar.f1444a.b() > 0 && q0Var != null) {
            int iD = yVar.f1444a.d();
            this.f3884g |= iD;
            p0 p0Var = (p0) androidx.compose.ui.layout.a.f151c.b(iD);
            if (p0Var != null) {
                Object objG = this.f3886i.g(p0Var);
                p3.g.b(objG);
                r0 r0Var = (r0) objG;
                c2.b bVarF = q0Var.f1419a.f(iD);
                long j4 = (bVarF.f973a << 48) | (bVarF.f974b << 32) | (bVarF.f975c << 16) | bVarF.f976d;
                long j5 = r0Var.f3942h;
                if (!i0.f(j4, j5)) {
                    r0Var.f3944j = j5;
                    r0Var.f3945k = j4;
                    r0Var.f3936b.setValue(Boolean.TRUE);
                    h2.x xVar = yVar.f1444a;
                    r0Var.f3937c.g(xVar.c());
                    r0Var.f3939e.g(xVar.a());
                    r0Var.f3938d.g(xVar.b());
                    e1 e1Var = this.f3887j;
                    e1Var.h(e1Var.g() + 1);
                    synchronized (f0.p.f1209c) {
                        i.g0 g0Var = f0.p.f1216j.f1151h;
                        if (g0Var != null) {
                            if (g0Var.h()) {
                                z4 = true;
                            }
                        }
                    }
                    if (z4) {
                        f0.p.a();
                        return d1Var;
                    }
                }
            }
        }
        return d1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0326  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(h2.q0 r34) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.l.f(h2.q0):void");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        int i4 = h2.m.f1406a;
        h2.h.b(view, this);
        h2.m.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        int i4 = h2.m.f1406a;
        h2.h.b(view, null);
        h2.m.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3883f) {
            this.f3884g = 0;
            this.f3883f = false;
            h2.q0 q0Var = this.f3885h;
            if (q0Var != null) {
                f(q0Var);
                this.f3885h = null;
            }
        }
    }
}
