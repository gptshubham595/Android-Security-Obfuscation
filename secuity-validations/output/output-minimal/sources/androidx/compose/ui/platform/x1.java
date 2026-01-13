package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class x1 {

    /* renamed from: f, reason: collision with root package name */
    public static final b f904f = new b(null);

    /* renamed from: g, reason: collision with root package name */
    public static final int f905g = 8;

    /* renamed from: h, reason: collision with root package name */
    private static final a f906h = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Rect f907a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    private final Rect f908b = new Rect();

    /* renamed from: c, reason: collision with root package name */
    private final Rect f909c = new Rect();

    /* renamed from: d, reason: collision with root package name */
    private final c f910d = new c(new c.a() { // from class: androidx.compose.ui.platform.w1
        @Override // androidx.compose.ui.platform.x1.c.a
        public final View a(View view, View view2) {
            return x1.p(this.f859a, view, view2);
        }
    });

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f911e = new ArrayList();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public x1 initialValue() {
            return new x1();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        public final x1 a() {
            Object obj = x1.f906h.get();
            v3.n.b(obj);
            return (x1) obj;
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        private final a f912a;

        /* renamed from: b, reason: collision with root package name */
        private final i.m0 f913b = i.x0.b();

        /* renamed from: c, reason: collision with root package name */
        private final i.n0 f914c = i.z0.b();

        /* renamed from: d, reason: collision with root package name */
        private final i.m0 f915d = i.x0.b();

        /* renamed from: e, reason: collision with root package name */
        private final i.i0 f916e = i.q0.b();

        /* renamed from: f, reason: collision with root package name */
        private View f917f;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public interface a {
            View a(View view, View view2);
        }

        public c(a aVar) {
            this.f912a = aVar;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            if (view == view2) {
                return 0;
            }
            if (view == null) {
                return -1;
            }
            if (view2 == null) {
                return 1;
            }
            View view3 = (View) this.f915d.e(view);
            View view4 = (View) this.f915d.e(view2);
            if (view3 == view4 && view3 != null) {
                if (view == view3) {
                    return -1;
                }
                return (view2 == view3 || this.f913b.e(view) == null) ? 1 : -1;
            }
            if (view3 != null) {
                view = view3;
            }
            if (view4 != null) {
                view2 = view4;
            }
            if (view3 == null && view4 == null) {
                return 0;
            }
            return this.f916e.c(view) < this.f916e.c(view2) ? -1 : 1;
        }

        public final void b() {
            this.f917f = null;
            this.f915d.k();
            this.f914c.m();
            this.f916e.j();
            this.f913b.k();
        }

        public final void c(ArrayList arrayList, View view) {
            this.f917f = view;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f916e.u((View) arrayList.get(i5), i5);
            }
            int size2 = arrayList.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i6 = size2 - 1;
                    View view2 = (View) arrayList.get(size2);
                    View viewA = this.f912a.a(view, view2);
                    if (viewA != null && this.f916e.a(viewA)) {
                        this.f913b.w(view2, viewA);
                        this.f914c.h(viewA);
                    }
                    if (i6 < 0) {
                        break;
                    } else {
                        size2 = i6;
                    }
                }
            }
            int size3 = arrayList.size() - 1;
            if (size3 < 0) {
                return;
            }
            while (true) {
                int i7 = size3 - 1;
                View view3 = (View) arrayList.get(size3);
                if (((View) this.f913b.e(view3)) != null && !this.f914c.a(view3)) {
                    d(view3);
                }
                if (i7 < 0) {
                    return;
                } else {
                    size3 = i7;
                }
            }
        }

        public final void d(View view) {
            View view2 = view;
            while (view != null) {
                View view3 = (View) this.f915d.e(view);
                if (view3 != null) {
                    if (view3 == view2) {
                        return;
                    }
                    view = view2;
                    view2 = view3;
                }
                this.f915d.w(view, view2);
                view = (View) this.f913b.e(view);
            }
        }
    }

    private final View c(ViewGroup viewGroup, Rect rect, int i5) {
        ViewGroup viewGroupJ = j(viewGroup, null);
        ArrayList arrayList = this.f911e;
        try {
            arrayList.clear();
            y1.d(viewGroupJ, arrayList, i5);
            if (arrayList.isEmpty()) {
                arrayList.clear();
                return null;
            }
            View viewE = e(viewGroupJ, null, rect, i5, arrayList);
            arrayList.clear();
            return viewE;
        } catch (Throwable th) {
            arrayList.clear();
            throw th;
        }
    }

    private final View e(ViewGroup viewGroup, View view, Rect rect, int i5, ArrayList arrayList) {
        Rect rect2 = this.f907a;
        if (view != null) {
            view.getFocusedRect(rect2);
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        } else if (rect != null) {
            rect2.set(rect);
        } else if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 17 || i5 == 33) {
                    n(viewGroup, rect2);
                } else if (i5 == 66 || i5 == 130) {
                    o(viewGroup, rect2);
                }
            } else if (viewGroup.getLayoutDirection() == 1) {
                n(viewGroup, rect2);
            } else {
                o(viewGroup, rect2);
            }
        } else if (viewGroup.getLayoutDirection() == 1) {
            o(viewGroup, rect2);
        } else {
            n(viewGroup, rect2);
        }
        if (i5 == 1 || i5 == 2) {
            return h(arrayList, viewGroup, view, i5);
        }
        if (i5 == 17 || i5 == 33 || i5 == 66 || i5 == 130) {
            return g(viewGroup, view, rect2, arrayList, i5);
        }
        throw new IllegalArgumentException("Unknown direction: " + i5);
    }

    private final View g(ViewGroup viewGroup, View view, Rect rect, ArrayList arrayList, int i5) {
        this.f908b.set(rect);
        if (i5 == 17) {
            this.f908b.offset(rect.width() + 1, 0);
        } else if (i5 == 33) {
            this.f908b.offset(0, rect.height() + 1);
        } else if (i5 == 66) {
            this.f908b.offset((-rect.width()) - 1, 0);
        } else if (i5 == 130) {
            this.f908b.offset(0, (-rect.height()) - 1);
        }
        int size = arrayList.size();
        View view2 = null;
        for (int i6 = 0; i6 < size; i6++) {
            View view3 = (View) arrayList.get(i6);
            if (!v3.n.a(view3, view) && !v3.n.a(view3, viewGroup)) {
                view3.getFocusedRect(this.f909c);
                viewGroup.offsetDescendantRectToMyCoords(view3, this.f909c);
                o0.g gVarE = p0.q1.e(this.f909c);
                o0.g gVarE2 = p0.q1.e(this.f908b);
                o0.g gVarE3 = p0.q1.e(rect);
                androidx.compose.ui.focus.b bVarD = androidx.compose.ui.focus.d.d(i5);
                if (androidx.compose.ui.focus.p.m(gVarE, gVarE2, gVarE3, bVarD != null ? bVarD.o() : androidx.compose.ui.focus.b.f174b.e())) {
                    this.f908b.set(this.f909c);
                    view2 = view3;
                }
            }
        }
        return view2;
    }

    private final View h(ArrayList arrayList, ViewGroup viewGroup, View view, int i5) {
        ArrayList arrayList2;
        try {
            this.f910d.c(arrayList, viewGroup);
            Collections.sort(arrayList, this.f910d);
            this.f910d.b();
            int size = arrayList.size();
            View viewL = null;
            if (size < 2) {
                return null;
            }
            if (i5 == 1) {
                arrayList2 = arrayList;
                viewL = l(view, arrayList2, size);
            } else if (i5 == 2) {
                arrayList2 = arrayList;
                viewL = k(view, arrayList2, size);
            } else if (i5 == 17 || i5 == 33 || i5 == 66 || i5 == 130) {
                arrayList2 = arrayList;
                viewL = g(viewGroup, view, this.f907a, arrayList2, i5);
            } else {
                arrayList2 = arrayList;
            }
            return viewL == null ? (View) arrayList2.get(size - 1) : viewL;
        } catch (Throwable th) {
            this.f910d.b();
            throw th;
        }
    }

    private final View i(ViewGroup viewGroup, View view, int i5) {
        View viewF = y1.f(view, viewGroup, i5);
        boolean z4 = true;
        View viewF2 = viewF;
        while (viewF != null) {
            if (viewF.isFocusable() && viewF.getVisibility() == 0 && (!viewF.isInTouchMode() || viewF.isFocusableInTouchMode())) {
                return viewF;
            }
            viewF = y1.f(viewF, viewGroup, i5);
            boolean z5 = !z4;
            if (!z4) {
                viewF2 = viewF2 != null ? y1.f(viewF2, viewGroup, i5) : null;
                if (viewF2 == viewF) {
                    break;
                }
            }
            z4 = z5;
        }
        return null;
    }

    private final ViewGroup j(ViewGroup viewGroup, View view) {
        if (view != null && view != viewGroup) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = null;
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                if (parent == viewGroup) {
                    if (viewGroup2 == null) {
                        break;
                    }
                    return viewGroup2;
                }
                ViewGroup viewGroup3 = (ViewGroup) parent;
                if (viewGroup3.getTouchscreenBlocksFocus() && view.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                    viewGroup2 = viewGroup3;
                }
                parent = viewGroup3.getParent();
            }
        }
        return viewGroup;
    }

    private final View k(View view, ArrayList arrayList, int i5) {
        int iLastIndexOf;
        int i6;
        if (i5 < 2) {
            return null;
        }
        return (view == null || (iLastIndexOf = arrayList.lastIndexOf(view)) < 0 || (i6 = iLastIndexOf + 1) >= i5) ? (View) arrayList.get(0) : (View) arrayList.get(i6);
    }

    private final View l(View view, ArrayList arrayList, int i5) {
        int iIndexOf;
        if (i5 < 2) {
            return null;
        }
        return (view == null || (iIndexOf = arrayList.indexOf(view)) <= 0) ? (View) arrayList.get(i5 - 1) : (View) arrayList.get(iIndexOf - 1);
    }

    private final boolean m(int i5) {
        return (i5 == 0 || i5 == -1) ? false : true;
    }

    private final void n(ViewGroup viewGroup, Rect rect) {
        int scrollY = viewGroup.getScrollY() + viewGroup.getHeight();
        int scrollX = viewGroup.getScrollX() + viewGroup.getWidth();
        rect.set(scrollX, scrollY, scrollX, scrollY);
    }

    private final void o(ViewGroup viewGroup, Rect rect) {
        int scrollY = viewGroup.getScrollY();
        int scrollX = viewGroup.getScrollX();
        rect.set(scrollX, scrollY, scrollX, scrollY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View p(x1 x1Var, View view, View view2) {
        if (x1Var.m(view2.getNextFocusForwardId())) {
            return y1.f(view2, view, 2);
        }
        return null;
    }

    public final View d(ViewGroup viewGroup, View view, int i5) {
        ViewGroup viewGroupJ = j(viewGroup, view);
        View viewI = i(viewGroupJ, view, i5);
        if (viewI != null) {
            return viewI;
        }
        ArrayList arrayList = this.f911e;
        try {
            arrayList.clear();
            y1.d(viewGroupJ, arrayList, i5);
            if (!arrayList.isEmpty()) {
                viewI = e(viewGroupJ, view, null, i5, arrayList);
            }
            arrayList.clear();
            return viewI;
        } catch (Throwable th) {
            arrayList.clear();
            throw th;
        }
    }

    public final View f(ViewGroup viewGroup, Rect rect, int i5) {
        this.f907a.set(rect);
        return c(viewGroup, this.f907a, i5);
    }
}
