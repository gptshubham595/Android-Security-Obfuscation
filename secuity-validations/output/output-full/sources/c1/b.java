package c1;

import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.example.sample.R;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f654d;

    /* renamed from: e, reason: collision with root package name */
    public IBinder f655e;

    /* renamed from: f, reason: collision with root package name */
    public z2 f656f;

    /* renamed from: g, reason: collision with root package name */
    public v.u f657g;

    /* renamed from: h, reason: collision with root package name */
    public f2 f658h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f659i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f660j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f661k;

    private final void setParentContext(v.u uVar) {
        if (this.f657g != uVar) {
            this.f657g = uVar;
            if (uVar != null) {
                this.f654d = null;
            }
            z2 z2Var = this.f656f;
            if (z2Var != null) {
                z2Var.e();
                this.f656f = null;
                if (isAttachedToWindow()) {
                    c();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f655e != iBinder) {
            this.f655e = iBinder;
            this.f654d = null;
        }
    }

    public abstract void a(v.q qVar, int i4);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i4, layoutParams);
    }

    public final void b() {
        if (this.f660j) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f656f == null) {
            try {
                this.f660j = true;
                this.f656f = a3.a(this, d(), new d0.f(-656146368, true, new a(0, this)));
            } finally {
                this.f660j = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v.u d() {
        v.y1 y1Var;
        h3.i iVar;
        y0 y0Var;
        int i4;
        v.u uVarB = this.f657g;
        if (uVarB == null) {
            uVarB = w2.b(this);
            if (uVarB == null) {
                Object parent = getParent();
                while (uVarB == null && (parent instanceof View)) {
                    View view = (View) parent;
                    uVarB = w2.b(view);
                    parent = view.getParent();
                }
            }
            if (uVarB != null) {
                v.u uVar = (!(uVarB instanceof v.y1) || ((v.t1) ((v.y1) uVarB).f3444t.getValue()).compareTo(v.t1.f3358e) > 0) ? uVarB : null;
                if (uVar != null) {
                    this.f654d = new WeakReference(uVar);
                }
            } else {
                uVarB = null;
            }
            if (uVarB == null) {
                WeakReference weakReference = this.f654d;
                if (weakReference == null || (uVarB = (v.u) weakReference.get()) == null || ((uVarB instanceof v.y1) && ((v.t1) ((v.y1) uVarB).f3444t.getValue()).compareTo(v.t1.f3358e) <= 0)) {
                    uVarB = null;
                }
                if (uVarB == null) {
                    if (!isAttachedToWindow()) {
                        y0.a.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    Object parent2 = getParent();
                    View view2 = this;
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    v.u uVarB2 = w2.b(view2);
                    if (uVarB2 == null) {
                        ((m2) o2.f791a.get()).getClass();
                        h3.j jVar = h3.j.f1457d;
                        d3.l lVar = w0.f916p;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            iVar = (h3.i) w0.f916p.getValue();
                        } else {
                            iVar = (h3.i) w0.f917q.get();
                            if (iVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        h3.i iVarT = iVar.t(jVar);
                        v.v0 v0Var = (v.v0) iVarT.c(v.u0.f3364e);
                        if (v0Var != null) {
                            y0 y0Var2 = new y0(v0Var);
                            v.r0 r0Var = (v.r0) y0Var2.f959f;
                            synchronized (r0Var.f3332a) {
                                r0Var.f3335d = false;
                                y0Var = y0Var2;
                            }
                        } else {
                            y0Var = 0;
                        }
                        p3.n nVar = new p3.n();
                        z1 z1Var = (z1) iVarT.c(h0.b.f1343m);
                        if (z1Var == null) {
                            z1Var = new z1();
                            nVar.f2530d = z1Var;
                        }
                        if (y0Var != 0) {
                            jVar = y0Var;
                        }
                        h3.i iVarT2 = iVarT.t(jVar).t(z1Var);
                        v.y1 y1Var2 = new v.y1(iVarT2);
                        synchronized (y1Var2.f3426b) {
                            i4 = 1;
                            y1Var2.f3443s = true;
                        }
                        b4.c cVarA = w3.u.a(iVarT2);
                        androidx.lifecycle.u uVarC = androidx.lifecycle.k0.c(view2);
                        androidx.lifecycle.w wVarA = uVarC != null ? uVarC.a() : null;
                        if (wVarA == null) {
                            y0.a.c("ViewTreeLifecycleOwner not found from " + view2);
                            throw new d3.d();
                        }
                        view2.addOnAttachStateChangeListener(new p2(view2, y1Var2));
                        wVarA.a(new t2(cVarA, y0Var, y1Var2, nVar, view2));
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, y1Var2);
                        Handler handler = view2.getHandler();
                        int i5 = x3.d.f3764a;
                        h3.i iVar2 = new x3.c(handler, "windowRecomposer cleanup", false).f3763i;
                        a4.z zVar = new a4.z(y1Var2, view2, dVar, i4);
                        w3.t tVar = w3.t.f3709g;
                        if ((2 & 1) != 0) {
                            iVar2 = h3.j.f1457d;
                        }
                        int i6 = 2;
                        if ((2 & 2) != 0) {
                            tVar = w3.t.f3706d;
                        }
                        h3.i iVarD = w3.u.d(h3.j.f1457d, iVar2, true);
                        d4.e eVar = w3.a0.f3649a;
                        if (iVarD != eVar && iVarD.c(h3.e.f1456d) == null) {
                            iVarD = iVarD.t(eVar);
                        }
                        w3.a v0Var2 = tVar == w3.t.f3707e ? new w3.v0(iVarD, zVar) : new w3.a1(iVarD, true);
                        v0Var2.a0(tVar, v0Var2, zVar);
                        view2.addOnAttachStateChangeListener(new z(i6, v0Var2));
                        y1Var = y1Var2;
                    } else {
                        if (!(uVarB2 instanceof v.y1)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        y1Var = (v.y1) uVarB2;
                    }
                    dVar = ((v.t1) y1Var.f3444t.getValue()).compareTo(v.t1.f3358e) > 0 ? y1Var : null;
                    if (dVar != null) {
                        this.f654d = new WeakReference(dVar);
                    }
                    return y1Var;
                }
            }
        }
        return uVarB;
    }

    public final boolean getHasComposition() {
        return this.f656f != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f659i;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f661k || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i6 - i4) - getPaddingRight(), (i7 - i5) - getPaddingBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        c();
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i4, i5);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i4)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i5)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i4);
        }
    }

    public final void setParentCompositionContext(v.u uVar) {
        setParentContext(uVar);
    }

    public final void setShowLayoutBounds(boolean z4) {
        this.f659i = z4;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((w) ((b1.r1) childAt)).setShowLayoutBounds(z4);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z4) {
        super.setTransitionGroup(z4);
        this.f661k = true;
    }

    public final void setViewCompositionStrategy(g2 g2Var) {
        f2 f2Var = this.f658h;
        if (f2Var != null) {
            f2Var.a();
        }
        ((k0) g2Var).getClass();
        z zVar = new z(1, this);
        addOnAttachStateChangeListener(zVar);
        q1 q1Var = new q1(1);
        r3.a.A(this).f2059a.add(q1Var);
        this.f658h = new f2(this, zVar, q1Var, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        b();
        super.addView(view, i4);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z4) {
        b();
        return super.addViewInLayout(view, i4, layoutParams, z4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, int i5) {
        b();
        super.addView(view, i4, i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i4, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
