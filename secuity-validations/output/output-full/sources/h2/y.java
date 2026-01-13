package h2;

import android.os.Build;
import android.view.animation.Interpolator;
import c1.x1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public x f1444a;

    public y(int i4, Interpolator interpolator, long j4) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f1444a = new w(x1.i(i4, interpolator, j4));
        } else {
            this.f1444a = new u(i4, interpolator, j4);
        }
    }
}
