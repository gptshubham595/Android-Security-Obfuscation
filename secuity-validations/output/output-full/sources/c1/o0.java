package c1;

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o0 implements v.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f788b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f789c;

    public /* synthetic */ o0(int i4, Object obj, Object obj2) {
        this.f787a = i4;
        this.f788b = obj;
        this.f789c = obj2;
    }

    @Override // v.g0
    public final void a() {
        int i4 = this.f787a;
        Object obj = this.f789c;
        Object obj2 = this.f788b;
        switch (i4) {
            case 0:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((q0) obj);
                break;
            case 1:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((r0) obj);
                break;
            default:
                m.t tVar = (m.t) obj2;
                View view = (View) obj;
                int i5 = tVar.f2126s - 1;
                tVar.f2126s = i5;
                if (i5 == 0) {
                    int i6 = h2.m.f1406a;
                    h2.h.b(view, null);
                    h2.m.a(view, null);
                    view.removeOnAttachStateChangeListener(tVar.f2127t);
                    break;
                }
                break;
        }
    }
}
