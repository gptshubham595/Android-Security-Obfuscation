package c1;

import android.view.View;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p2 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v.y1 f801e;

    public p2(View view, v.y1 y1Var) {
        this.f800d = view;
        this.f801e = y1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f800d.removeOnAttachStateChangeListener(this);
        this.f801e.s();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
