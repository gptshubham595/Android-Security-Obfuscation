package c1;

import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c0 extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f674f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(d0 d0Var, int i4) {
        super(1);
        this.f673e = i4;
        this.f674f = d0Var;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f673e) {
            case 0:
                d0 d0Var = this.f674f;
                return Boolean.valueOf(d0Var.f685d.getParent().requestSendAccessibilityEvent(d0Var.f685d, (AccessibilityEvent) obj));
            default:
                b2 b2Var = (b2) obj;
                if (b2Var.f670e.contains(b2Var)) {
                    d0 d0Var2 = this.f674f;
                    d0Var2.f685d.getSnapshotObserver().a(b2Var, d0Var2.M, new b1.i0(b2Var, d0Var2));
                }
                return d3.n.f1059a;
        }
    }
}
