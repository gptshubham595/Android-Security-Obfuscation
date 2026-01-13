package h2;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f1377d;

    /* renamed from: e, reason: collision with root package name */
    public ViewTreeObserver f1378e;

    /* renamed from: f, reason: collision with root package name */
    public final s f1379f;

    public e(View view, s sVar) {
        this.f1377d = view;
        this.f1378e = view.getViewTreeObserver();
        this.f1379f = sVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f1378e.isAlive();
        View view = this.f1377d;
        if (zIsAlive) {
            this.f1378e.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f1379f.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f1378e = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f1378e.isAlive();
        View view2 = this.f1377d;
        if (zIsAlive) {
            this.f1378e.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
