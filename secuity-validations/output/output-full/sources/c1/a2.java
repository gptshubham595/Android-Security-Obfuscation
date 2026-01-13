package c1;

import android.view.MotionEvent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a2 {

    /* renamed from: a, reason: collision with root package name */
    public static final a2 f652a = new a2();

    public final boolean a(MotionEvent motionEvent, int i4) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i4)) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i4)) & Integer.MAX_VALUE) < 2139095040;
    }
}
