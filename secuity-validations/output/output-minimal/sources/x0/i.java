package x0;

import android.view.MotionEvent;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f5911a = new i();

    private i() {
    }

    public final long a(MotionEvent motionEvent, int i5) {
        float rawX = motionEvent.getRawX(i5);
        float rawY = motionEvent.getRawY(i5);
        return o0.f.e((Float.floatToRawIntBits(rawY) & 4294967295L) | (Float.floatToRawIntBits(rawX) << 32));
    }
}
