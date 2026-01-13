package k2;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: m, reason: collision with root package name */
    private final View f3257m;

    /* renamed from: n, reason: collision with root package name */
    private ViewTreeObserver f3258n;

    /* renamed from: o, reason: collision with root package name */
    private final Runnable f3259o;

    private h(View view, Runnable runnable) {
        this.f3257m = view;
        this.f3258n = view.getViewTreeObserver();
        this.f3259o = runnable;
    }

    public static h a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        h hVar = new h(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(hVar);
        view.addOnAttachStateChangeListener(hVar);
        return hVar;
    }

    public void b() {
        if (this.f3258n.isAlive()) {
            this.f3258n.removeOnPreDrawListener(this);
        } else {
            this.f3257m.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f3257m.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f3259o.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3258n = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
