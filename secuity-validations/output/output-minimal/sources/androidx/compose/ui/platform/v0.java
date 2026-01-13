package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v0 extends ViewGroup {

    /* renamed from: m, reason: collision with root package name */
    private final HashMap f856m;

    /* renamed from: n, reason: collision with root package name */
    private final HashMap f857n;

    public v0(Context context) {
        super(context);
        setClipChildren(false);
        this.f856m = new HashMap();
        this.f857n = new HashMap();
    }

    public Void a(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<Object, d1.g0> getHolderToLayoutNode() {
        return this.f856m;
    }

    public final HashMap<d1.g0, Object> getLayoutNodeToHolder() {
        return this.f857n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return (ViewParent) a(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        Iterator it = this.f856m.keySet().iterator();
        if (it.hasNext()) {
            e.b.a(it.next());
            throw null;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (!(View.MeasureSpec.getMode(i5) == 1073741824)) {
            a1.a.a("widthMeasureSpec should be EXACTLY");
        }
        if (!(View.MeasureSpec.getMode(i6) == 1073741824)) {
            a1.a.a("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i5), View.MeasureSpec.getSize(i6));
        Iterator it = this.f856m.keySet().iterator();
        if (it.hasNext()) {
            e.b.a(it.next());
            throw null;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            d1.g0 g0Var = (d1.g0) this.f856m.get(childAt);
            if (childAt.isLayoutRequested() && g0Var != null) {
                d1.g0.x1(g0Var, false, false, false, 7, null);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
    }
}
