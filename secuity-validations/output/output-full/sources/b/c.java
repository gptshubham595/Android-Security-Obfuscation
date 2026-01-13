package b;

import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements androidx.lifecycle.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f250e;

    public /* synthetic */ c(v vVar, j jVar) {
        this.f249d = vVar;
        this.f250e = jVar;
    }

    @Override // androidx.lifecycle.s
    public final void b(androidx.lifecycle.u uVar, androidx.lifecycle.o oVar) {
        if (oVar == androidx.lifecycle.o.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.f250e.getOnBackInvokedDispatcher();
            p3.g.d(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            b1.m mVar = this.f249d.f292b;
            mVar.l(new t2.i(onBackInvokedDispatcher, 0), 1);
            mVar.l(new t2.i(onBackInvokedDispatcher, 1000000), 0);
        }
    }
}
