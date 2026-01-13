package h2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f1420a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1421b;

    public r(View view, y yVar) {
        this.f1420a = yVar;
        this.f1421b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y yVar = this.f1420a;
        yVar.f1444a.e(1.0f);
        u.f(this.f1421b, yVar);
    }
}
