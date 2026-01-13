package androidx.compose.ui.platform;

import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import v.f3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: m, reason: collision with root package name */
    private WeakReference f539m;

    /* renamed from: n, reason: collision with root package name */
    private IBinder f540n;

    /* renamed from: o, reason: collision with root package name */
    private v.w f541o;

    /* renamed from: p, reason: collision with root package name */
    private v.x f542p;

    /* renamed from: q, reason: collision with root package name */
    private u3.a f543q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f544r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f545s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f546t;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: androidx.compose.ui.platform.a$a, reason: collision with other inner class name */
    static final class C0008a extends v3.o implements u3.p {
        C0008a() {
            super(2);
        }

        public final void c(v.l lVar, int i5) {
            if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(-656146368, i5, -1, "androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.<anonymous> (ComposeView.android.kt:249)");
            }
            a.this.a(lVar, 0);
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public a(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.f543q = z2.f931a.a().a(this);
    }

    private final v.x b(v.x xVar) {
        v.x xVar2 = i(xVar) ? xVar : null;
        if (xVar2 != null) {
            this.f539m = new WeakReference(xVar2);
        }
        return xVar;
    }

    private final void c() {
        if (this.f545s) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    private final void f() {
        if (this.f541o == null) {
            try {
                this.f545s = true;
                this.f541o = o3.c(this, j(), d0.f.b(-656146368, true, new C0008a()));
            } finally {
                this.f545s = false;
            }
        }
    }

    private final boolean i(v.x xVar) {
        return !(xVar instanceof v.f3) || ((f3.d) ((v.f3) xVar).n0().getValue()).compareTo(f3.d.f5247n) > 0;
    }

    private final v.x j() {
        v.x xVar;
        v.x xVarB = this.f542p;
        if (xVarB == null) {
            v.x xVarD = k3.d(this);
            v.x xVar2 = null;
            xVarB = xVarD != null ? b(xVarD) : null;
            if (xVarB == null) {
                WeakReference weakReference = this.f539m;
                if (weakReference != null && (xVar = (v.x) weakReference.get()) != null && i(xVar)) {
                    xVar2 = xVar;
                }
                return xVar2 == null ? b(k3.h(this)) : xVar2;
            }
        }
        return xVarB;
    }

    private final void setParentContext(v.x xVar) {
        if (this.f542p != xVar) {
            this.f542p = xVar;
            if (xVar != null) {
                this.f539m = null;
            }
            v.w wVar = this.f541o;
            if (wVar != null) {
                wVar.a();
                this.f541o = null;
                if (isAttachedToWindow()) {
                    f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f540n != iBinder) {
            this.f540n = iBinder;
            this.f539m = null;
        }
    }

    public abstract void a(v.l lVar, int i5);

    @Override // android.view.ViewGroup
    public void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i5, layoutParams);
    }

    public final void d() {
        if (this.f542p == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        f();
    }

    public final void e() {
        v.w wVar = this.f541o;
        if (wVar != null) {
            wVar.a();
        }
        this.f541o = null;
        requestLayout();
    }

    public void g(boolean z4, int i5, int i6, int i7, int i8) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i7 - i5) - getPaddingRight(), (i8 - i6) - getPaddingBottom());
        }
    }

    public final boolean getHasComposition() {
        return this.f541o != null;
    }

    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f544r;
    }

    public void h(int i5, int i6) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i5, i6);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i5)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i6) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i6)));
        setMeasuredDimension(childAt.getMeasuredWidth() + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.f546t || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        g(z4, i5, i6, i7, i8);
    }

    @Override // android.view.View
    protected final void onMeasure(int i5, int i6) {
        f();
        h(i5, i6);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i5) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i5);
        }
    }

    public final void setParentCompositionContext(v.x xVar) {
        setParentContext(xVar);
    }

    public final void setShowLayoutBounds(boolean z4) {
        this.f544r = z4;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((d1.k1) childAt).setShowLayoutBounds(z4);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z4) {
        super.setTransitionGroup(z4);
        this.f546t = true;
    }

    public final void setViewCompositionStrategy(z2 z2Var) {
        u3.a aVar = this.f543q;
        if (aVar != null) {
            aVar.a();
        }
        this.f543q = z2Var.a(this);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5) {
        c();
        super.addView(view, i5);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i5, ViewGroup.LayoutParams layoutParams, boolean z4) {
        c();
        return super.addViewInLayout(view, i5, layoutParams, z4);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, int i6) {
        c();
        super.addView(view, i5, i6);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i5, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
