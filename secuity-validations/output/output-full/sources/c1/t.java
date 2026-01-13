package c1;

import android.os.SystemClock;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f837e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f838f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(w wVar, int i4) {
        super(0);
        this.f837e = i4;
        this.f838f = wVar;
    }

    @Override // o3.a
    public final Object a() {
        int actionMasked;
        switch (this.f837e) {
            case 0:
                w wVar = this.f838f;
                MotionEvent motionEvent = wVar.f904t0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    wVar.f906u0 = SystemClock.uptimeMillis();
                    wVar.post(wVar.f915z0);
                }
                return d3.n.f1059a;
            default:
                return this.f838f.get_viewTreeOwners();
        }
    }
}
