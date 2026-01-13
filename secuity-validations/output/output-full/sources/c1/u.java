package c1;

import android.view.MotionEvent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f846d;

    public u(w wVar) {
        this.f846d = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f846d;
        wVar.removeCallbacks(this);
        MotionEvent motionEvent = wVar.f904t0;
        if (motionEvent != null) {
            boolean z4 = motionEvent.getToolType(0) == 3;
            int actionMasked = motionEvent.getActionMasked();
            if (z4) {
                if (actionMasked == 10 || actionMasked == 1) {
                    return;
                }
            } else if (actionMasked == 1) {
                return;
            }
            int i4 = 7;
            if (actionMasked != 7 && actionMasked != 9) {
                i4 = 2;
            }
            w wVar2 = this.f846d;
            wVar2.F(motionEvent, i4, wVar2.f906u0, false);
        }
    }
}
