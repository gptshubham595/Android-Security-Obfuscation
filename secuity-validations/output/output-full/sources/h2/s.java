package h2;

import android.animation.ValueAnimator;
import android.view.View;
import b1.d1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f1423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f1424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d1 f1425f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f1426g;

    public s(View view, y yVar, d1 d1Var, ValueAnimator valueAnimator) {
        this.f1423d = view;
        this.f1424e = yVar;
        this.f1425f = d1Var;
        this.f1426g = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u.i(this.f1423d, this.f1424e, this.f1425f);
        this.f1426g.start();
    }
}
