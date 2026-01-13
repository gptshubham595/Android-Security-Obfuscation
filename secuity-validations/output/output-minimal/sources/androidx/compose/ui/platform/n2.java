package androidx.compose.ui.platform;

import android.view.MotionEvent;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class n2 {

    /* renamed from: a, reason: collision with root package name */
    public static final n2 f744a = new n2();

    private n2() {
    }

    public final boolean a(MotionEvent motionEvent, int i5) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i5)) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i5)) & Integer.MAX_VALUE) < 2139095040;
    }
}
