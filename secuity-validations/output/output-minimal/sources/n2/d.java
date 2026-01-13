package n2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import n2.b;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class d extends FrameLayout {

    /* renamed from: o, reason: collision with root package name */
    private static final Object f3769o = new Object();

    /* renamed from: m, reason: collision with root package name */
    private final List f3770m;

    /* renamed from: n, reason: collision with root package name */
    private c f3771n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    class a implements b.a.InterfaceC0072a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f3772a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3773b;

        a(FrameLayout.LayoutParams layoutParams, View view) {
            this.f3772a = layoutParams;
            this.f3773b = view;
        }

        @Override // n2.b.a.InterfaceC0072a
        public void a(int i5) {
            FrameLayout.LayoutParams layoutParams = this.f3772a;
            layoutParams.width = i5;
            this.f3773b.setLayoutParams(layoutParams);
        }

        @Override // n2.b.a.InterfaceC0072a
        public void b(float f5) {
            this.f3773b.setTranslationX(f5);
        }

        @Override // n2.b.a.InterfaceC0072a
        public void c(Drawable drawable) {
            this.f3773b.setBackground(drawable);
        }

        @Override // n2.b.a.InterfaceC0072a
        public void d(float f5) {
            this.f3773b.setAlpha(f5);
        }

        @Override // n2.b.a.InterfaceC0072a
        public void e(float f5) {
            this.f3773b.setTranslationY(f5);
        }

        @Override // n2.b.a.InterfaceC0072a
        public void f(int i5) {
            FrameLayout.LayoutParams layoutParams = this.f3772a;
            layoutParams.height = i5;
            this.f3773b.setLayoutParams(layoutParams);
        }

        @Override // n2.b.a.InterfaceC0072a
        public void g(e2.e eVar) {
            FrameLayout.LayoutParams layoutParams = this.f3772a;
            layoutParams.leftMargin = eVar.f1917a;
            layoutParams.topMargin = eVar.f1918b;
            layoutParams.rightMargin = eVar.f1919c;
            layoutParams.bottomMargin = eVar.f1920d;
            this.f3773b.setLayoutParams(layoutParams);
        }

        @Override // n2.b.a.InterfaceC0072a
        public void h(boolean z4) {
            this.f3773b.setVisibility(z4 ? 0 : 4);
        }
    }

    public d(Context context, List list) {
        super(context);
        this.f3770m = new ArrayList();
        setProtections(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.content.Context r7, int r8, n2.b r9) {
        /*
            r6 = this;
            n2.b$a r0 = r9.c()
            int r1 = r9.e()
            r2 = 1
            r3 = 4
            r4 = -1
            if (r1 == r2) goto L48
            r2 = 2
            if (r1 == r2) goto L41
            if (r1 == r3) goto L38
            r2 = 8
            if (r1 != r2) goto L1d
            int r9 = r0.m()
            r1 = 80
            goto L4e
        L1d:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Unexpected side: "
            r8.append(r0)
            int r9 = r9.e()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L38:
            int r9 = r0.q()
            r1 = 5
        L3d:
            r5 = r4
            r4 = r9
            r9 = r5
            goto L4e
        L41:
            int r9 = r0.m()
            r1 = 48
            goto L4e
        L48:
            int r9 = r0.q()
            r1 = 3
            goto L3d
        L4e:
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r2.<init>(r4, r9, r1)
            e2.e r9 = r0.n()
            int r1 = r9.f1917a
            r2.leftMargin = r1
            int r1 = r9.f1918b
            r2.topMargin = r1
            int r1 = r9.f1919c
            r2.rightMargin = r1
            int r9 = r9.f1920d
            r2.bottomMargin = r9
            android.view.View r9 = new android.view.View
            r9.<init>(r7)
            java.lang.Object r7 = n2.d.f3769o
            r9.setTag(r7)
            float r7 = r0.o()
            r9.setTranslationX(r7)
            float r7 = r0.p()
            r9.setTranslationY(r7)
            float r7 = r0.k()
            r9.setAlpha(r7)
            boolean r7 = r0.r()
            if (r7 == 0) goto L8d
            r3 = 0
        L8d:
            r9.setVisibility(r3)
            android.graphics.drawable.Drawable r7 = r0.l()
            r9.setBackground(r7)
            n2.d$a r7 = new n2.d$a
            r7.<init>(r2, r9)
            r0.t(r7)
            r6.addView(r9, r8, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.d.a(android.content.Context, int, n2.b):void");
    }

    private void b() {
        if (this.f3770m.isEmpty()) {
            return;
        }
        this.f3771n = new c(getOrInstallSystemBarStateMonitor(), this.f3770m);
        int childCount = getChildCount();
        int i5 = this.f3771n.i();
        for (int i6 = 0; i6 < i5; i6++) {
            a(getContext(), i6 + childCount, this.f3771n.h(i6));
        }
    }

    private void c() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(b2.a.P);
        if (tag instanceof g) {
            g gVar = (g) tag;
            if (gVar.k()) {
                return;
            }
            gVar.h();
            viewGroup.setTag(b2.a.P, null);
        }
    }

    private void d() {
        if (this.f3771n != null) {
            removeViews(getChildCount() - this.f3771n.i(), this.f3771n.i());
            int i5 = this.f3771n.i();
            for (int i6 = 0; i6 < i5; i6++) {
                this.f3771n.h(i6).c().t(null);
            }
            this.f3771n.g();
            this.f3771n = null;
        }
    }

    private g getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(b2.a.P);
        if (tag instanceof g) {
            return (g) tag;
        }
        g gVar = new g(viewGroup);
        viewGroup.setTag(b2.a.P, gVar);
        return gVar;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f3769o) {
            c cVar = this.f3771n;
            int childCount = getChildCount() - (cVar != null ? cVar.i() : 0);
            if (i5 > childCount || i5 < 0) {
                i5 = childCount;
            }
        }
        super.addView(view, i5, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3771n != null) {
            d();
        }
        b();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        c();
    }

    public void setProtections(List<b> list) {
        this.f3770m.clear();
        this.f3770m.addAll(list);
        if (isAttachedToWindow()) {
            d();
            b();
            requestApplyInsets();
        }
    }
}
