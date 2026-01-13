package c1;

import android.content.Context;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p0 extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f795f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f796g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(int i4, Object obj, Object obj2) {
        super(1);
        this.f794e = i4;
        this.f795f = obj;
        this.f796g = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o3.c
    public final Object h(Object obj) {
        View viewH;
        int i4 = 1;
        switch (this.f794e) {
            case 0:
                Context context = (Context) this.f795f;
                Context applicationContext = context.getApplicationContext();
                q0 q0Var = (q0) this.f796g;
                applicationContext.registerComponentCallbacks(q0Var);
                return new o0(z ? 1 : 0, context, q0Var);
            case 1:
                Context context2 = (Context) this.f795f;
                Context applicationContext2 = context2.getApplicationContext();
                r0 r0Var = (r0) this.f796g;
                applicationContext2.registerComponentCallbacks(r0Var);
                return new o0(i4, context2, r0Var);
            case 2:
                w0 w0Var = (w0) this.f795f;
                x0 x0Var = (x0) this.f796g;
                synchronized (w0Var.f920h) {
                    w0Var.f922j.remove(x0Var);
                }
                return d3.n.f1059a;
            case 3:
                ((Choreographer) ((y0) this.f795f).f958e).removeFrameCallback((x0) this.f796g);
                return d3.n.f1059a;
            case 4:
                View view = (View) obj;
                View view2 = (View) this.f795f;
                t1 t1Var = new t1(view.getNextFocusForwardId());
                View view3 = null;
                View view4 = null;
                while (true) {
                    viewH = k0.h(view, t1Var, view4);
                    if (viewH == null && view != view2) {
                        ViewParent parent = view.getParent();
                        if (parent != null && (parent instanceof View)) {
                            View view5 = (View) parent;
                            view4 = view;
                            view = view5;
                        }
                    }
                }
                view3 = viewH;
                return Boolean.valueOf(view3 == ((View) this.f796g));
            case 5:
                p pVar = (p) obj;
                o3.e eVar = (o3.e) this.f796g;
                z2 z2Var = (z2) this.f795f;
                if (!z2Var.f969f) {
                    androidx.lifecycle.w wVarA = pVar.f792a.a();
                    z2Var.f971h = eVar;
                    if (z2Var.f970g == null) {
                        z2Var.f970g = wVarA;
                        wVarA.a(z2Var);
                    } else if (wVarA.f234c.compareTo(androidx.lifecycle.p.f218f) >= 0) {
                        z2Var.f968e.A(new d0.f(1330788943, true, new y2(z2Var, eVar, i4)));
                    }
                }
                return d3.n.f1059a;
            case 6:
                m.t tVar = (m.t) this.f795f;
                View view6 = (View) this.f796g;
                m.m mVar = tVar.f2127t;
                if (tVar.f2126s == 0) {
                    int i5 = h2.m.f1406a;
                    h2.h.b(view6, mVar);
                    if (view6.isAttachedToWindow()) {
                        view6.requestApplyInsets();
                    }
                    view6.addOnAttachStateChangeListener(mVar);
                    h2.m.a(view6, mVar);
                }
                tVar.f2126s++;
                return new o0(2, tVar, view6);
            case 7:
                z0.c0 c0Var = (z0.c0) obj;
                z0.d0 d0Var = (z0.d0) this.f795f;
                b1.a aVar = ((n0.z) this.f796g).C;
                c0Var.getClass();
                long j4 = 0;
                z0.c0.a(c0Var, d0Var);
                d0Var.O(o1.b.q((4294967295L & j4) | (j4 << 32), d0Var.f3857h), 0.0f, aVar);
                return d3.n.f1059a;
            case 8:
                ((t.b) this.f795f).f2880a.setValue(new m.i((m.s) this.f796g, (m.s) obj));
                return d3.n.f1059a;
            default:
                b1.o0 o0Var = (b1.o0) obj;
                z0.h0 h0Var = (z0.h0) this.f795f;
                if (h0Var.f3868r.f3887j.g() > 0) {
                    o0Var.f477d = true;
                    b1.r0 r0Var2 = o0Var.f480g;
                    z0.m mVarX = r0Var2.X();
                    if (o1.b.j(o0Var.f478e, 9223372034707292159L)) {
                        o0Var.f478e = o.d.x(mVarX.b(0L));
                        o0Var.f479f = mVarX.x();
                    }
                    r0Var2.Z().G.b();
                    long jX = mVarX.x();
                    i.f0 f0Var = ((z0.l) this.f796g).f3886i;
                    int i6 = (int) (jX >> 32);
                    int i7 = (int) (4294967295L & jX);
                    for (z0.p0 p0Var : androidx.compose.ui.layout.a.f150b) {
                        Object objG = f0Var.g(p0Var);
                        p3.g.b(objG);
                        z0.r0 r0Var3 = (z0.r0) objG;
                        z0.q0 q0Var2 = (z0.q0) p0Var;
                        androidx.compose.ui.layout.a.a(o0Var, q0Var2.f3928c, r0Var3.f3942h, i6, i7);
                        if (((Boolean) r0Var3.f3936b.getValue()).booleanValue()) {
                            androidx.compose.ui.layout.a.a(o0Var, r0Var3.f3940f, r0Var3.f3944j, i6, i7);
                            androidx.compose.ui.layout.a.a(o0Var, r0Var3.f3941g, r0Var3.f3945k, i6, i7);
                        }
                        androidx.compose.ui.layout.a.a(o0Var, q0Var2.f3929d, r0Var3.f3943i, i6, i7);
                    }
                    if (h0Var.f3868r.f3888k.h()) {
                        i.b0 b0Var = h0Var.f3868r.f3888k;
                        Object[] objArr = b0Var.f1470a;
                        int i8 = b0Var.f1471b;
                        for (int i9 = 0; i9 < i8; i9++) {
                            v.y0 y0Var = (v.y0) objArr[i9];
                            z0.k kVar = (z0.k) h0Var.f3868r.f3889l.get(i9);
                            Rect rect = (Rect) y0Var.getValue();
                            o0Var.a(kVar.b(), rect.left);
                            o0Var.a(kVar.d(), rect.top);
                            o0Var.a(kVar.c(), rect.right);
                            o0Var.a(kVar.a(), rect.bottom);
                        }
                    }
                }
                return d3.n.f1059a;
        }
    }
}
